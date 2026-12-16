package org.apache.http.impl.cookie;

import java.util.Iterator;
import java.util.List;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie2;
import org.apache.http.message.ParserCursor;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BestMatchSpec implements CookieSpec {
    private BrowserCompatSpec compat;
    private final String[] datepatterns;
    private RFC2109Spec obsoleteStrict;
    private final boolean oneHeader;
    private RFC2965Spec strict;

    public BestMatchSpec(String[] r3, boolean r4) {
        if (r3 != null) goto L5;
        String[] r5 = null;
    L6:
        this.datepatterns = r5;
        this.oneHeader = r4;
        return;
    L5:
        r5 = (String[]) r3.clone();
        goto L6
    }

    private BrowserCompatSpec getCompat() {
        if (this.compat != null) goto L6;
        this.compat = new BrowserCompatSpec(this.datepatterns);
    L6:
        return this.compat;
    }

    private RFC2109Spec getObsoleteStrict() {
        if (this.obsoleteStrict != null) goto L6;
        this.obsoleteStrict = new RFC2109Spec(this.datepatterns, this.oneHeader);
    L6:
        return this.obsoleteStrict;
    }

    private RFC2965Spec getStrict() {
        if (this.strict != null) goto L6;
        this.strict = new RFC2965Spec(this.datepatterns, this.oneHeader);
    L6:
        return this.strict;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Header> formatCookies(List<Cookie> r6) {
        if (r6 == null) goto L21;
        Iterator<Cookie> r3 = r6.iterator();
        int r4 = Integer.MAX_VALUE;
        boolean r5 = true;
    L5:
        if (r3.hasNext() == false) goto L12;
        Cookie r7 = r3.next();
        if ((r7 instanceof SetCookie2) == true) goto L10;
        r5 = false;
    L10:
        if (r7.getVersion() >= r4) goto L5;
        r4 = r7.getVersion();
        goto L5
    L12:
        if (r4 <= 0) goto L19;
        if (r5 == false) goto L17;
        return getStrict().formatCookies(r6);
    L17:
        return getObsoleteStrict().formatCookies(r6);
    L19:
        return getCompat().formatCookies(r6);
    L21:
        throw new IllegalArgumentException("List of cookies may not be null");
    }

    @Override // org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return getStrict().getVersion();
    }

    @Override // org.apache.http.cookie.CookieSpec
    public Header getVersionHeader() {
        return getStrict().getVersionHeader();
    }

    @Override // org.apache.http.cookie.CookieSpec
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L17;
        if (r4 == null) goto L15;
        if (r3.getVersion() <= 0) goto L13;
        if ((r3 instanceof SetCookie2) == false) goto L11;
        return getStrict().match(r3, r4);
    L11:
        return getObsoleteStrict().match(r3, r4);
    L13:
        return getCompat().match(r3, r4);
    L15:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L17:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Cookie> parse(Header r10, CookieOrigin r11) throws MalformedCookieException {
        if (r10 == null) goto L36;
        if (r11 == null) goto L34;
        HeaderElement[] r3 = r10.getElements();
        int r4 = r3.length;
        int r5 = 0;
        boolean r6 = false;
        boolean r7 = false;
    L6:
        if (r5 >= r4) goto L14;
        HeaderElement r8 = r3[r5];
        if (r8.getParameterByName("version") == null) goto L11;
        r7 = true;
    L11:
        if (r8.getParameterByName("expires") == null) goto L13;
        r6 = true;
    L13:
        r5 = r5 + 1;
        goto L6
    L14:
        if (r6 == true) goto L23;
        if (r7 == false) goto L23;
        if ("Set-Cookie2".equals(r10.getName()) == false) goto L22;
        return getStrict().parse(r3, r11);
    L22:
        return getObsoleteStrict().parse(r3, r11);
    L23:
        NetscapeDraftHeaderParser r9 = NetscapeDraftHeaderParser.DEFAULT;
        if ((r10 instanceof FormattedHeader) == false) goto L26;
        FormattedHeader r12 = (FormattedHeader) r10;
        CharArrayBuffer r13 = r12.getBuffer();
        ParserCursor r14 = new ParserCursor(r12.getValuePos(), r13.length());
    L30:
        return getCompat().parse(new HeaderElement[]{r9.parseHeader(r13, r14)}, r11);
    L26:
        String r15 = r10.getValue();
        if (r15 == null) goto L32;
        r13 = new CharArrayBuffer(r15.length());
        r13.append(r15);
        r14 = new ParserCursor(0, r13.length());
        goto L30
    L32:
        throw new MalformedCookieException("Header value is null");
    L34:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L36:
        throw new IllegalArgumentException("Header may not be null");
    }

    public String toString() {
        return "best-match";
    }

    @Override // org.apache.http.cookie.CookieSpec
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L17;
        if (r4 == null) goto L15;
        if (r3.getVersion() > 0) goto L7;
        getCompat().validate(r3, r4);
        return;
    L7:
        if ((r3 instanceof SetCookie2) == false) goto L10;
        getStrict().validate(r3, r4);
        return;
    L10:
        getObsoleteStrict().validate(r3, r4);
        return;
    L15:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L17:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    public BestMatchSpec() {
        this(null, false);
    }
}
