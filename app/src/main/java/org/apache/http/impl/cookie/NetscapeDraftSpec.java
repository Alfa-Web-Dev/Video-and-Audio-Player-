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
public class NetscapeDraftSpec extends CookieSpecBase {
    protected static final String EXPIRES_PATTERN = "EEE, dd-MMM-yy HH:mm:ss z";
    private final String[] datepatterns;

    public NetscapeDraftSpec(String[] r3) {
        if (r3 == null) goto L5;
        this.datepatterns = (String[]) r3.clone();
    L6:
        registerAttribHandler("path", new BasicPathHandler());
        registerAttribHandler("domain", new NetscapeDomainHandler());
        registerAttribHandler("max-age", new BasicMaxAgeHandler());
        registerAttribHandler("secure", new BasicSecureHandler());
        registerAttribHandler("comment", new BasicCommentHandler());
        registerAttribHandler("expires", new BasicExpiresHandler(this.datepatterns));
        return;
    L5:
        this.datepatterns = new String[]{EXPIRES_PATTERN};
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
        String r7 = r6.getValue();
        if (r7 == null) goto L14;
        r3.append("=");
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
    public List<Cookie> parse(Header r6, CookieOrigin r7) throws MalformedCookieException {
        if (r6 == null) goto L21;
        if (r7 == null) goto L19;
        if (r6.getName().equalsIgnoreCase("Set-Cookie") == false) goto L17;
        NetscapeDraftHeaderParser r3 = NetscapeDraftHeaderParser.DEFAULT;
        if ((r6 instanceof FormattedHeader) == false) goto L9;
        FormattedHeader r8 = (FormattedHeader) r6;
        CharArrayBuffer r4 = r8.getBuffer();
        ParserCursor r5 = new ParserCursor(r8.getValuePos(), r4.length());
    L13:
        return parse(new HeaderElement[]{r3.parseHeader(r4, r5)}, r7);
    L9:
        String r9 = r6.getValue();
        if (r9 == null) goto L15;
        r4 = new CharArrayBuffer(r9.length());
        r4.append(r9);
        r5 = new ParserCursor(0, r4.length());
        goto L13
    L15:
        throw new MalformedCookieException("Header value is null");
    L17:
        throw new MalformedCookieException("Unrecognized cookie header '" + r6.toString() + "'");
    L19:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L21:
        throw new IllegalArgumentException("Header may not be null");
    }

    public String toString() {
        return "netscape";
    }

    public NetscapeDraftSpec() {
        this(null);
    }
}
