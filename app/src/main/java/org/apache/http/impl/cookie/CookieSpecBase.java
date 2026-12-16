package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class CookieSpecBase extends AbstractCookieSpec {
    public CookieSpecBase() {
    }

    protected static String getDefaultDomain(CookieOrigin r3) {
        return r3.getHost();
    }

    protected static String getDefaultPath(CookieOrigin r3) {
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

    @Override // org.apache.http.cookie.CookieSpec
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L14;
        Iterator<CookieAttributeHandler> r5 = getAttribHandlers().iterator();
    L6:
        if (r5.hasNext() == false) goto L11;
        if (r5.next().match(r3, r4) == true) goto L6;
        return false;
    L11:
        return true;
    L14:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L16:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    protected List<Cookie> parse(HeaderElement[] r10, CookieOrigin r11) throws MalformedCookieException {
        ArrayList r3 = new ArrayList(r10.length);
        int r4 = r10.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        HeaderElement r6 = r10[r5];
        String r7 = r6.getName();
        String r8 = r6.getValue();
        if (r7 == null) goto L16;
        if (r7.length() == 0) goto L16;
        BasicClientCookie r9 = new BasicClientCookie(r7, r8);
        r9.setPath(getDefaultPath(r11));
        r9.setDomain(getDefaultDomain(r11));
        NameValuePair[] r12 = r6.getParameters();
        int r13 = r12.length - 1;
    L9:
        if (r13 < 0) goto L14;
        NameValuePair r14 = r12[r13];
        String r15 = r14.getName().toLowerCase(Locale.ENGLISH);
        r9.setAttribute(r15, r14.getValue());
        CookieAttributeHandler r16 = findAttribHandler(r15);
        if (r16 == null) goto L13;
        r16.parse(r9, r14.getValue());
    L13:
        r13 = r13 - 1;
        goto L9
    L14:
        r3.add(r9);
        r5 = r5 + 1;
    L16:
        throw new MalformedCookieException("Cookie name may not be empty");
    L17:
        return r3;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L12;
        if (r4 == null) goto L10;
        Iterator<CookieAttributeHandler> r5 = getAttribHandlers().iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        r5.next().validate(r3, r4);
        goto L6
    L8:
        return;
    L10:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L12:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
