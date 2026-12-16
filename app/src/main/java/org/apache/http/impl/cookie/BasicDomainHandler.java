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
public class BasicDomainHandler implements CookieAttributeHandler {
    public BasicDomainHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r5, CookieOrigin r6) {
        if (r5 == null) goto L23;
        if (r6 == null) goto L21;
        String r7 = r6.getHost();
        String r8 = r5.getDomain();
        if (r8 != null) goto L8;
        return false;
    L8:
        if (r7.equals(r8) == false) goto L11;
        return true;
    L11:
        if (r8.startsWith(".") == true) goto L14;
        r8 = '.' + r8;
    L14:
        if (r7.endsWith(r8) == false) goto L16;
    L19:
        return true;
    L16:
        if (r7.equals(r8.substring(1)) == true) goto L19;
        return false;
    L21:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L23:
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
    public void validate(Cookie r6, CookieOrigin r7) throws MalformedCookieException {
        if (r6 == null) goto L28;
        if (r7 == null) goto L26;
        String r8 = r7.getHost();
        String r9 = r6.getDomain();
        if (r9 == null) goto L24;
        if (r8.contains(".") == false) goto L19;
        if (r8.endsWith(r9) == false) goto L11;
        return;
    L11:
        if (r9.startsWith(".") == false) goto L14;
        r9 = r9.substring(1, r9.length());
    L14:
        if (r8.equals(r9) == false) goto L17;
        return;
    L17:
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + r9 + "\". Domain of origin: \"" + r8 + "\"");
    L19:
        if (r8.equals(r9) == false) goto L22;
        return;
    L22:
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + r9 + "\". Domain of origin: \"" + r8 + "\"");
    L24:
        throw new CookieRestrictionViolationException("Cookie domain may not be null");
    L26:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L28:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
