package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.FormattedHeader;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookiePriorityComparator;
import cz.msebera.android.httpclient.cookie.CookieSpec;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.message.BufferedHeader;
import cz.msebera.android.httpclient.message.ParserCursor;
import cz.msebera.android.httpclient.message.TokenParser;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class RFC6265CookieSpec implements CookieSpec {
    private static final char COMMA_CHAR = ',';
    private static final char DQUOTE_CHAR = '\"';
    private static final char EQUAL_CHAR = '=';
    private static final char ESCAPE_CHAR = '\\';
    private static final char PARAM_DELIMITER = ';';
    private static final BitSet SPECIAL_CHARS = null;
    private static final BitSet TOKEN_DELIMS = null;
    private static final BitSet VALUE_DELIMS = null;
    private final Map<String, CookieAttributeHandler> attribHandlerMap;
    private final CookieAttributeHandler[] attribHandlers;
    private final TokenParser tokenParser;

    static {
        TOKEN_DELIMS = TokenParser.INIT_BITSET(new int[]{61, 59});
        VALUE_DELIMS = TokenParser.INIT_BITSET(new int[]{59});
        SPECIAL_CHARS = TokenParser.INIT_BITSET(new int[]{32, 34, 44, 59, 92});
    }

    protected RFC6265CookieSpec(CommonCookieAttributeHandler... r7) {
        this.attribHandlers = (CookieAttributeHandler[]) r7.clone();
        this.attribHandlerMap = new ConcurrentHashMap(r7.length);
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        CommonCookieAttributeHandler r5 = r7[r4];
        this.attribHandlerMap.put(r5.getAttributeName().toLowerCase(Locale.ROOT), r5);
        r4 = r4 + 1;
        goto L3
    L5:
        this.tokenParser = TokenParser.INSTANCE;
    }

    static String getDefaultDomain(CookieOrigin r3) {
        return r3.getHost();
    }

    static String getDefaultPath(CookieOrigin r3) {
        String r4 = r3.getPath();
        int r5 = r4.lastIndexOf(47);
        if (r5 < 0) goto L8;
        if (r5 != 0) goto L7;
        r5 = 1;
    L7:
        return r4.substring(0, r5);
    L8:
        return r4;
    }

    boolean containsChars(CharSequence r4, BitSet r5) {
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L10;
        if (r5.get(r4.charAt(r3)) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    boolean containsSpecialChar(CharSequence r3) {
        return containsChars(r3, SPECIAL_CHARS);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public List<Header> formatCookies(List<Cookie> r10) {
        Args.notEmpty(r10, "List of cookies");
        if (r10.size() <= 1) goto L5;
        ArrayList r3 = new ArrayList(r10);
        Collections.sort(r3, CookiePriorityComparator.INSTANCE);
        r10 = r3;
    L5:
        CharArrayBuffer r4 = new CharArrayBuffer(r10.size() * 20);
        r4.append("Cookie");
        r4.append(": ");
        int r5 = 0;
    L7:
        if (r5 >= r10.size()) goto L26;
        Cookie r6 = r10.get(r5);
        if (r5 <= 0) goto L11;
        r4.append(PARAM_DELIMITER);
        r4.append(TokenParser.SP);
    L11:
        r4.append(r6.getName());
        String r7 = r6.getValue();
        if (r7 == null) goto L25;
        r4.append(EQUAL_CHAR);
        if (containsSpecialChar(r7) == false) goto L24;
        r4.append('\"');
        int r8 = 0;
    L17:
        if (r8 >= r7.length()) goto L23;
        char r9 = r7.charAt(r8);
        if (r9 == '\"') goto L21;
        if (r9 == '\\') goto L21;
    L22:
        r4.append(r9);
        r8 = r8 + 1;
    L21:
        r4.append('\\');
        goto L22
    L23:
        r4.append('\"');
        goto L25
    L24:
        r4.append(r7);
    L25:
        r5 = r5 + 1;
        goto L7
    L26:
        ArrayList r11 = new ArrayList(1);
        r11.add(new BufferedHeader(r4));
        return r11;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public final int getVersion() {
        return 0;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public final Header getVersionHeader() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public final boolean match(Cookie r6, CookieOrigin r7) {
        Args.notNull(r6, "Cookie");
        Args.notNull(r7, "Cookie origin");
        CookieAttributeHandler[] r3 = this.attribHandlers;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        if (r3[r5].match(r6, r7) == false) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public final List<Cookie> parse(Header r7, CookieOrigin r8) throws MalformedCookieException {
        Args.notNull(r7, "Header");
        Args.notNull(r8, "Cookie origin");
        if (r7.getName().equalsIgnoreCase("Set-Cookie") == false) goto L51;
        if ((r7 instanceof FormattedHeader) == false) goto L7;
        FormattedHeader r3 = (FormattedHeader) r7;
        CharArrayBuffer r4 = r3.getBuffer();
        ParserCursor r5 = new ParserCursor(r3.getValuePos(), r4.length());
    L10:
        String r6 = this.tokenParser.parseToken(r4, r5, TOKEN_DELIMS);
        if (r6.isEmpty() == false) goto L15;
        return Collections.EMPTY_LIST;
    L15:
        if (r5.atEnd() == true) goto L17;
        char r9 = r4.charAt(r5.getPos());
        r5.updatePos(r5.getPos() + 1);
        if (r9 != '=') goto L47;
        String r10 = this.tokenParser.parseValue(r4, r5, VALUE_DELIMS);
        if (r5.atEnd() == true) goto L23;
        r5.updatePos(r5.getPos() + 1);
    L23:
        BasicClientCookie r11 = new BasicClientCookie(r6, r10);
        r11.setPath(getDefaultPath(r8));
        r11.setDomain(getDefaultDomain(r8));
        r11.setCreationDate(new Date());
        LinkedHashMap r12 = new LinkedHashMap();
    L25:
        if (r5.atEnd() == true) goto L36;
        String r13 = this.tokenParser.parseToken(r4, r5, TOKEN_DELIMS).toLowerCase(Locale.ROOT);
        if (r5.atEnd() == true) goto L33;
        char r14 = r4.charAt(r5.getPos());
        r5.updatePos(r5.getPos() + 1);
        if (r14 != '=') goto L33;
        String r15 = this.tokenParser.parseToken(r4, r5, VALUE_DELIMS);
        if (r5.atEnd() == true) goto L34;
        r5.updatePos(r5.getPos() + 1);
    L34:
        r11.setAttribute(r13, r15);
        r12.put(r13, r15);
    L33:
        r15 = null;
        goto L34
    L36:
        if (r12.containsKey("max-age") == false) goto L38;
        r12.remove("expires");
    L38:
        Iterator r16 = r12.entrySet().iterator();
    L40:
        if (r16.hasNext() == false) goto L45;
        Map.Entry r17 = (Map.Entry) r16.next();
        String r18 = (String) r17.getKey();
        String r19 = (String) r17.getValue();
        CookieAttributeHandler r20 = this.attribHandlerMap.get(r18);
        if (r20 == null) goto L40;
        r20.parse(r11, r19);
        goto L40
    L45:
        return Collections.singletonList(r11);
    L47:
        throw new MalformedCookieException("Cookie value is invalid: '" + r7.toString() + "'");
    L17:
        return Collections.EMPTY_LIST;
    L7:
        String r21 = r7.getValue();
        if (r21 == null) goto L49;
        r4 = new CharArrayBuffer(r21.length());
        r4.append(r21);
        r5 = new ParserCursor(0, r4.length());
        goto L10
    L49:
        throw new MalformedCookieException("Header value is null");
    L51:
        throw new MalformedCookieException("Unrecognized cookie header: '" + r7.toString() + "'");
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public final void validate(Cookie r5, CookieOrigin r6) throws MalformedCookieException {
        Args.notNull(r5, "Cookie");
        Args.notNull(r6, "Cookie origin");
        CookieAttributeHandler[] r3 = this.attribHandlers;
        int r4 = r3.length;
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L5;
        r3[r7].validate(r5, r6);
        r7 = r7 + 1;
        goto L3
    }
}
