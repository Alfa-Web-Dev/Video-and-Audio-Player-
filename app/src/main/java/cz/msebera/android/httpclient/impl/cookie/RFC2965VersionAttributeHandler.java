package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.ClientCookie;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookieRestrictionViolationException;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.cookie.SetCookie2;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RFC2965VersionAttributeHandler implements CommonCookieAttributeHandler {
    public RFC2965VersionAttributeHandler() {
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "version";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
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
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if ((r3 instanceof SetCookie2) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof ClientCookie) == true) goto L7;
        return;
    L7:
        if (((ClientCookie) r3).containsAttribute("version") == false) goto L10;
        return;
    L10:
        throw new CookieRestrictionViolationException("Violates RFC 2965. Version attribute is required.");
    }
}
