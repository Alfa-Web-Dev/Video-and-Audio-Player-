package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookieRestrictionViolationException;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RFC2109VersionHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {
    public RFC2109VersionHandler() {
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "version";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (r4 == null) goto L14;
        if (r4.trim().isEmpty() == true) goto L12;
        r3.setVersion(Integer.parseInt(r4));     // Catch: NumberFormatException -> L8
        return;
    L8:
        e = move-exception;
        throw new MalformedCookieException("Invalid version: " + e.getMessage());
    L12:
        throw new MalformedCookieException("Blank value for version attribute");
    L14:
        throw new MalformedCookieException("Missing value for version attribute");
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.AbstractCookieAttributeHandler, cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (r3.getVersion() < 0) goto L6;
        return;
    L6:
        throw new CookieRestrictionViolationException("Cookie version may not be negative");
    }
}
