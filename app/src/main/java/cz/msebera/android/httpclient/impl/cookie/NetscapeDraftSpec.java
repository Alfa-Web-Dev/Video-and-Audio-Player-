package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.FormattedHeader;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.Obsolete;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.message.BufferedHeader;
import cz.msebera.android.httpclient.message.ParserCursor;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Obsolete
@Contract(threading = ThreadingBehavior.SAFE)
public class NetscapeDraftSpec extends CookieSpecBase {
    protected static final String EXPIRES_PATTERN = "EEE, dd-MMM-yy HH:mm:ss z";

    public NetscapeDraftSpec(String[] r9) {
        BasicPathHandler r3 = new BasicPathHandler();
        NetscapeDomainHandler r4 = new NetscapeDomainHandler();
        BasicSecureHandler r5 = new BasicSecureHandler();
        BasicCommentHandler r6 = new BasicCommentHandler();
        if (r9 == null) goto L5;
        String[] r10 = (String[]) r9.clone();
    L6:
        super(new CommonCookieAttributeHandler[]{r3, r4, r5, r6, new BasicExpiresHandler(r10)});
        return;
    L5:
        r10 = new String[]{EXPIRES_PATTERN};
        goto L6
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public List<Header> formatCookies(List<Cookie> r5) {
        Args.notEmpty(r5, "List of cookies");
        CharArrayBuffer r3 = new CharArrayBuffer(r5.size() * 20);
        r3.append("Cookie");
        r3.append(": ");
        int r4 = 0;
    L4:
        if (r4 >= r5.size()) goto L12;
        Cookie r6 = r5.get(r4);
        if (r4 <= 0) goto L8;
        r3.append("; ");
    L8:
        r3.append(r6.getName());
        String r7 = r6.getValue();
        if (r7 == null) goto L11;
        r3.append("=");
        r3.append(r7);
    L11:
        r4 = r4 + 1;
        goto L4
    L12:
        ArrayList r8 = new ArrayList(1);
        r8.add(new BufferedHeader(r3));
        return r8;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public int getVersion() {
        return 0;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public Header getVersionHeader() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public List<Cookie> parse(Header r6, CookieOrigin r7) throws MalformedCookieException {
        Args.notNull(r6, "Header");
        Args.notNull(r7, "Cookie origin");
        if (r6.getName().equalsIgnoreCase("Set-Cookie") == false) goto L15;
        NetscapeDraftHeaderParser r3 = NetscapeDraftHeaderParser.DEFAULT;
        if ((r6 instanceof FormattedHeader) == false) goto L7;
        FormattedHeader r8 = (FormattedHeader) r6;
        CharArrayBuffer r4 = r8.getBuffer();
        ParserCursor r5 = new ParserCursor(r8.getValuePos(), r4.length());
    L11:
        return parse(new HeaderElement[]{r3.parseHeader(r4, r5)}, r7);
    L7:
        String r9 = r6.getValue();
        if (r9 == null) goto L13;
        r4 = new CharArrayBuffer(r9.length());
        r4.append(r9);
        r5 = new ParserCursor(0, r4.length());
        goto L11
    L13:
        throw new MalformedCookieException("Header value is null");
    L15:
        throw new MalformedCookieException("Unrecognized cookie header '" + r6.toString() + "'");
    }

    public String toString() {
        return "netscape";
    }

    NetscapeDraftSpec(CommonCookieAttributeHandler... r3) {
        super(r3);
    }

    public NetscapeDraftSpec() {
        this(null);
    }
}
