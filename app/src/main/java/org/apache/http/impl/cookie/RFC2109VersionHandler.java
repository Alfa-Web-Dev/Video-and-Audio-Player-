package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2109VersionHandler extends AbstractCookieAttributeHandler {
    public RFC2109VersionHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L16;
        if (r4 == null) goto L14;
        if (r4.trim().length() == 0) goto L12;
        r3.setVersion(Integer.parseInt(r4));     // Catch: NumberFormatException -> L8
        return;
    L8:
        e = move-exception;
        throw new MalformedCookieException("Invalid version: " + e.getMessage());
    L12:
        throw new MalformedCookieException("Blank value for version attribute");
    L14:
        throw new MalformedCookieException("Missing value for version attribute");
    L16:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.impl.cookie.AbstractCookieAttributeHandler, org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L9;
        if (r3.getVersion() < 0) goto L7;
        return;
    L7:
        throw new CookieRestrictionViolationException("Cookie version may not be negative");
    L9:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
