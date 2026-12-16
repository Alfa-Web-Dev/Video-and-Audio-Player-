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
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RFC2109DomainHandler implements CommonCookieAttributeHandler {
    public RFC2109DomainHandler() {
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "domain";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        String r5 = r4.getHost();
        String r6 = r3.getDomain();
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r5.equals(r6) == false) goto L8;
        return true;
    L8:
        if (r6.startsWith(".") == true) goto L10;
    L12:
        return false;
    L10:
        if (r5.endsWith(r6) == false) goto L12;
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (r4 == null) goto L11;
        if (r4.trim().isEmpty() == true) goto L9;
        r3.setDomain(r4);
        return;
    L9:
        throw new MalformedCookieException("Blank value for domain attribute");
    L11:
        throw new MalformedCookieException("Missing value for domain attribute");
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r8, CookieOrigin r9) throws MalformedCookieException {
        Args.notNull(r8, "Cookie");
        Args.notNull(r9, "Cookie origin");
        String r10 = r9.getHost();
        String r11 = r8.getDomain();
        if (r11 == null) goto L31;
        if (r11.equals(r10) == false) goto L7;
        return;
    L7:
        if (r11.indexOf(46) == (-1)) goto L28;
        if (r11.startsWith(".") == false) goto L26;
        int r5 = r11.indexOf(46, 1);
        if (r5 < 0) goto L24;
        if (r5 == (r11.length() - 1)) goto L24;
        String r12 = r10.toLowerCase(Locale.ROOT);
        if (r12.endsWith(r11) == false) goto L22;
        if (r12.substring(0, r12.length() - r11.length()).indexOf(46) != (-1)) goto L20;
        return;
    L20:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: host minus domain may not contain any dots");
    L22:
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + r11 + "\". Domain of origin: \"" + r12 + "\"");
    L24:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: domain must contain an embedded dot");
    L26:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: domain must start with a dot");
    L28:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" does not match the host \"" + r10 + "\"");
    L31:
        throw new CookieRestrictionViolationException("Cookie domain may not be null");
    }
}
