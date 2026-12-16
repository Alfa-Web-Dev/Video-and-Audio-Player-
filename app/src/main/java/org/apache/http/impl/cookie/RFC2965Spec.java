package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class RFC2965Spec extends RFC2109Spec {
    public RFC2965Spec() {
        this(null, false);
    }

    private static CookieOrigin adjustEffectiveHost(CookieOrigin r4) {
        String r3 = r4.getHost();
        int r5 = 0;
    L4:
        if (r5 >= r3.length()) goto L13;
        char r6 = r3.charAt(r5);
        if (r6 == '.') goto L11;
        if (r6 == ':') goto L11;
        r5 = r5 + 1;
    L11:
        return r4;
    L13:
        return new CookieOrigin(r3 + ".local", r4.getPort(), r4.getPath(), r4.isSecure());
    }

    private List<Cookie> createCookies(HeaderElement[] r11, CookieOrigin r12) throws MalformedCookieException {
        ArrayList r3 = new ArrayList(r11.length);
        int r4 = r11.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L20;
        HeaderElement r6 = r11[r5];
        String r7 = r6.getName();
        String r8 = r6.getValue();
        if (r7 == null) goto L19;
        if (r7.length() == 0) goto L19;
        BasicClientCookie2 r9 = new BasicClientCookie2(r7, r8);
        r9.setPath(CookieSpecBase.getDefaultPath(r12));
        r9.setDomain(CookieSpecBase.getDefaultDomain(r12));
        r9.setPorts(new int[]{r12.getPort()});
        NameValuePair[] r10 = r6.getParameters();
        HashMap r13 = new HashMap(r10.length);
        int r14 = r10.length - 1;
    L9:
        if (r14 < 0) goto L11;
        NameValuePair r15 = r10[r14];
        r13.put(r15.getName().toLowerCase(Locale.ENGLISH), r15);
        r14 = r14 - 1;
        goto L9
    L11:
        Iterator r16 = r13.entrySet().iterator();
    L13:
        if (r16.hasNext() == false) goto L17;
        NameValuePair r17 = (NameValuePair) ((Map.Entry) r16.next()).getValue();
        String r18 = r17.getName().toLowerCase(Locale.ENGLISH);
        r9.setAttribute(r18, r17.getValue());
        CookieAttributeHandler r19 = findAttribHandler(r18);
        if (r19 == null) goto L13;
        r19.parse(r9, r17.getValue());
        goto L13
    L17:
        r3.add(r9);
        r5 = r5 + 1;
    L19:
        throw new MalformedCookieException("Cookie name may not be empty");
    L20:
        return r3;
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec
    protected void formatCookieAsVer(CharArrayBuffer r3, Cookie r4, int r5) {
        super.formatCookieAsVer(r3, r4, r5);
        if ((r4 instanceof ClientCookie) == false) goto L20;
        String r6 = ((ClientCookie) r4).getAttribute("port");
        if (r6 == null) goto L21;
        r3.append("; $Port");
        r3.append("=\"");
        if (r6.trim().length() <= 0) goto L15;
        int[] r7 = r4.getPorts();
        if (r7 == null) goto L15;
        int r8 = r7.length;
        int r9 = 0;
    L11:
        if (r9 >= r8) goto L15;
        if (r9 <= 0) goto L14;
        r3.append(",");
    L14:
        r3.append(Integer.toString(r7[r9]));
        r9 = r9 + 1;
    L15:
        r3.append("\"");
        return;
    L21:
        return;
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec, org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return 1;
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec, org.apache.http.cookie.CookieSpec
    public Header getVersionHeader() {
        CharArrayBuffer r3 = new CharArrayBuffer(40);
        r3.append("Cookie2");
        r3.append(": ");
        r3.append("$Version=");
        r3.append(Integer.toString(getVersion()));
        return new BufferedHeader(r3);
    }

    @Override // org.apache.http.impl.cookie.CookieSpecBase, org.apache.http.cookie.CookieSpec
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        return super.match(r3, adjustEffectiveHost(r4));
    L7:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L9:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec, org.apache.http.cookie.CookieSpec
    public List<Cookie> parse(Header r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r3.getName().equalsIgnoreCase("Set-Cookie2") == false) goto L9;
        return createCookies(r3.getElements(), adjustEffectiveHost(r4));
    L9:
        throw new MalformedCookieException("Unrecognized cookie header '" + r3.toString() + "'");
    L11:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L13:
        throw new IllegalArgumentException("Header may not be null");
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec
    public String toString() {
        return "rfc2965";
    }

    @Override // org.apache.http.impl.cookie.RFC2109Spec, org.apache.http.impl.cookie.CookieSpecBase, org.apache.http.cookie.CookieSpec
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        super.validate(r3, adjustEffectiveHost(r4));
        return;
    L7:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L9:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    public RFC2965Spec(String[] r3, boolean r4) {
        super(r3, r4);
        registerAttribHandler("domain", new RFC2965DomainAttributeHandler());
        registerAttribHandler("port", new RFC2965PortAttributeHandler());
        registerAttribHandler("commenturl", new RFC2965CommentUrlAttributeHandler());
        registerAttribHandler("discard", new RFC2965DiscardAttributeHandler());
        registerAttribHandler("version", new RFC2965VersionAttributeHandler());
    }

    @Override // org.apache.http.impl.cookie.CookieSpecBase
    protected List<Cookie> parse(HeaderElement[] r3, CookieOrigin r4) throws MalformedCookieException {
        return createCookies(r3, adjustEffectiveHost(r4));
    }
}
