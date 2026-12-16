package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.List;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.message.ParserCursor;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BrowserCompatSpec extends CookieSpecBase {

    @Deprecated
    protected static final String[] DATE_PATTERNS = null;
    private static final String[] DEFAULT_DATE_PATTERNS = null;
    private final String[] datepatterns;

    static {
        DATE_PATTERNS = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", DateUtils.PATTERN_RFC1036, "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"};
        DEFAULT_DATE_PATTERNS = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", DateUtils.PATTERN_RFC1036, "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"};
    }

    public BrowserCompatSpec(String[] r3) {
        if (r3 == null) goto L5;
        this.datepatterns = (String[]) r3.clone();
    L6:
        registerAttribHandler("path", new BasicPathHandler());
        registerAttribHandler("domain", new BasicDomainHandler());
        registerAttribHandler("max-age", new BasicMaxAgeHandler());
        registerAttribHandler("secure", new BasicSecureHandler());
        registerAttribHandler("comment", new BasicCommentHandler());
        registerAttribHandler("expires", new BasicExpiresHandler(this.datepatterns));
        return;
    L5:
        this.datepatterns = DEFAULT_DATE_PATTERNS;
        goto L6
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Header> formatCookies(List<Cookie> r5) {
        if (r5 == null) goto L20;
        if (r5.isEmpty() == true) goto L18;
        CharArrayBuffer r3 = new CharArrayBuffer(r5.size() * 20);
        r3.append("Cookie");
        r3.append(": ");
        int r4 = 0;
    L7:
        if (r4 >= r5.size()) goto L15;
        Cookie r6 = r5.get(r4);
        if (r4 <= 0) goto L11;
        r3.append("; ");
    L11:
        r3.append(r6.getName());
        r3.append("=");
        String r7 = r6.getValue();
        if (r7 == null) goto L14;
        r3.append(r7);
    L14:
        r4 = r4 + 1;
        goto L7
    L15:
        ArrayList r8 = new ArrayList(1);
        r8.add(new BufferedHeader(r3));
        return r8;
    L18:
        throw new IllegalArgumentException("List of cookies may not be empty");
    L20:
        throw new IllegalArgumentException("List of cookies may not be null");
    }

    @Override // org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return 0;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public Header getVersionHeader() {
        return null;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Cookie> parse(Header r10, CookieOrigin r11) throws MalformedCookieException {
        if (r10 == null) goto L34;
        if (r11 == null) goto L32;
        if (r10.getName().equalsIgnoreCase("Set-Cookie") == false) goto L30;
        HeaderElement[] r3 = r10.getElements();
        int r4 = r3.length;
        int r5 = 0;
        boolean r6 = false;
        boolean r7 = false;
    L8:
        if (r5 >= r4) goto L16;
        HeaderElement r8 = r3[r5];
        if (r8.getParameterByName("version") == null) goto L13;
        r7 = true;
    L13:
        if (r8.getParameterByName("expires") == null) goto L15;
        r6 = true;
    L15:
        r5 = r5 + 1;
        goto L8
    L16:
        if (r6 == true) goto L18;
        if (r7 == false) goto L18;
    L26:
        return parse(r3, r11);
    L18:
        NetscapeDraftHeaderParser r9 = NetscapeDraftHeaderParser.DEFAULT;
        if ((r10 instanceof FormattedHeader) == false) goto L21;
        FormattedHeader r12 = (FormattedHeader) r10;
        CharArrayBuffer r13 = r12.getBuffer();
        ParserCursor r14 = new ParserCursor(r12.getValuePos(), r13.length());
    L24:
        r3 = new HeaderElement[]{r9.parseHeader(r13, r14)};
        goto L26
    L21:
        String r15 = r10.getValue();
        if (r15 == null) goto L28;
        r13 = new CharArrayBuffer(r15.length());
        r13.append(r15);
        r14 = new ParserCursor(0, r13.length());
        goto L24
    L28:
        throw new MalformedCookieException("Header value is null");
    L30:
        throw new MalformedCookieException("Unrecognized cookie header '" + r10.toString() + "'");
    L32:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L34:
        throw new IllegalArgumentException("Header may not be null");
    }

    public String toString() {
        return "compatibility";
    }

    public BrowserCompatSpec() {
        this(null);
    }
}
