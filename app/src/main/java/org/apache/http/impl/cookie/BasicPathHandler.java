package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicPathHandler implements CookieAttributeHandler {
    public BasicPathHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r7, CookieOrigin r8) {
        if (r7 == null) goto L26;
        if (r8 == null) goto L24;
        String r9 = r8.getPath();
        String r10 = r7.getPath();
        if (r10 != null) goto L8;
        r10 = "/";
    L8:
        if (r10.length() > 1) goto L10;
    L12:
        boolean r3 = r9.startsWith(r10);
        if (r3 == true) goto L15;
    L22:
        return r3;
    L15:
        if (r9.length() == r10.length()) goto L22;
        if (r10.endsWith("/") == true) goto L22;
        if (r9.charAt(r10.length()) != '/') goto L21;
        return true;
    L21:
        return false;
    L10:
        if (r10.endsWith("/") == false) goto L12;
        r10 = r10.substring(0, r10.length() - 1);
        goto L12
    L24:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L26:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L10;
        if (r4 != null) goto L5;
    L6:
        r4 = "/";
    L7:
        r3.setPath(r4);
        return;
    L5:
        if (r4.trim().length() != 0) goto L7;
    L10:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r4, CookieOrigin r5) throws MalformedCookieException {
        if (match(r4, r5) == false) goto L6;
        return;
    L6:
        throw new CookieRestrictionViolationException("Illegal path attribute \"" + r4.getPath() + "\". Path of origin: \"" + r5.getPath() + "\"");
    }
}
