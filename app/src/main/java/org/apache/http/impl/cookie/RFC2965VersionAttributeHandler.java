package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.cookie.SetCookie2;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2965VersionAttributeHandler implements CookieAttributeHandler {
    public RFC2965VersionAttributeHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        return true;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        int r5 = Integer.parseInt(r4);     // Catch: NumberFormatException -> L6
    L7:
        if (r5 < 0) goto L11;
        r3.setVersion(r5);
        return;
    L11:
        throw new MalformedCookieException("Invalid cookie version.");
    L6:
        r5 = -1;
        goto L7
    L13:
        throw new MalformedCookieException("Missing value for version attribute");
    L15:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L14;
        if ((r3 instanceof SetCookie2) == true) goto L6;
        return;
    L6:
        if ((r3 instanceof ClientCookie) == true) goto L8;
        return;
    L8:
        if (((ClientCookie) r3).containsAttribute("version") == false) goto L11;
        return;
    L11:
        throw new CookieRestrictionViolationException("Violates RFC 2965. Version attribute is required.");
    L14:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
