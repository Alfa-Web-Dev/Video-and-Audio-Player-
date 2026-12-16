package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2109DomainHandler implements CookieAttributeHandler {
    public RFC2109DomainHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L20;
        if (r4 == null) goto L18;
        String r5 = r4.getHost();
        String r6 = r3.getDomain();
        if (r6 != null) goto L8;
        return false;
    L8:
        if (r5.equals(r6) == false) goto L10;
        return true;
    L10:
        if (r6.startsWith(".") == true) goto L12;
    L14:
        return false;
    L12:
        if (r5.endsWith(r6) == false) goto L14;
        return true;
    L18:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L20:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r4.trim().length() == 0) goto L9;
        r3.setDomain(r4);
        return;
    L9:
        throw new MalformedCookieException("Blank value for domain attribute");
    L11:
        throw new MalformedCookieException("Missing value for domain attribute");
    L13:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r8, CookieOrigin r9) throws MalformedCookieException {
        if (r8 == null) goto L37;
        if (r9 == null) goto L35;
        String r10 = r9.getHost();
        String r11 = r8.getDomain();
        if (r11 == null) goto L33;
        if (r11.equals(r10) == false) goto L9;
        return;
    L9:
        if (r11.indexOf(46) == (-1)) goto L30;
        if (r11.startsWith(".") == false) goto L28;
        int r5 = r11.indexOf(46, 1);
        if (r5 < 0) goto L26;
        if (r5 == (r11.length() - 1)) goto L26;
        String r12 = r10.toLowerCase(Locale.ENGLISH);
        if (r12.endsWith(r11) == false) goto L24;
        if (r12.substring(0, r12.length() - r11.length()).indexOf(46) != (-1)) goto L22;
        return;
    L22:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: host minus domain may not contain any dots");
    L24:
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + r11 + "\". Domain of origin: \"" + r12 + "\"");
    L26:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: domain must contain an embedded dot");
    L28:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" violates RFC 2109: domain must start with a dot");
    L30:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r11 + "\" does not match the host \"" + r10 + "\"");
    L33:
        throw new CookieRestrictionViolationException("Cookie domain may not be null");
    L35:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L37:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
