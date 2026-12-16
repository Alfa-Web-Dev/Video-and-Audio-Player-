package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicSecureHandler extends AbstractCookieAttributeHandler {
    public BasicSecureHandler() {
    }

    @Override // org.apache.http.impl.cookie.AbstractCookieAttributeHandler, org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L14;
        if (r3.isSecure() == true) goto L7;
        return true;
    L7:
        if (r4.isSecure() == true) goto L17;
        return false;
    L17:
        return true;
    L14:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L16:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L6;
        r3.setSecure(true);
        return;
    L6:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
