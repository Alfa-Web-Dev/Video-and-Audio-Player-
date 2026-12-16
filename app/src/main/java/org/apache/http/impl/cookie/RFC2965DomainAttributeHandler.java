package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2965DomainAttributeHandler implements CookieAttributeHandler {
    public RFC2965DomainAttributeHandler() {
    }

    public boolean domainMatch(String r3, String r4) {
        if (r3.equals(r4) == false) goto L5;
        return true;
    L5:
        if (r4.startsWith(".") == true) goto L7;
        return false;
    L7:
        if (r3.endsWith(r4) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        String r5 = r4.getHost().toLowerCase(Locale.ENGLISH);
        String r6 = r3.getDomain();
        if (domainMatch(r5, r6) == true) goto L8;
        return false;
    L8:
        if (r5.substring(0, r5.length() - r6.length()).indexOf(46) != (-1)) goto L11;
        return true;
    L11:
        return false;
    L13:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L15:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L16;
        if (r4 == null) goto L14;
        if (r4.trim().length() == 0) goto L12;
        String r5 = r4.toLowerCase(Locale.ENGLISH);
        if (r5.startsWith(".") == true) goto L9;
        r5 = '.' + r5;
    L9:
        r3.setDomain(r5);
        return;
    L12:
        throw new MalformedCookieException("Blank value for domain attribute");
    L14:
        throw new MalformedCookieException("Missing value for domain attribute");
    L16:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r7, CookieOrigin r8) throws MalformedCookieException {
        if (r7 == null) goto L41;
        if (r8 == null) goto L39;
        String r9 = r8.getHost();
        Locale r3 = Locale.ENGLISH;
        String r10 = r9.toLowerCase(r3);
        if (r7.getDomain() == null) goto L37;
        String r4 = r7.getDomain().toLowerCase(r3);
        if ((r7 instanceof ClientCookie) == false) goto L32;
        if (((ClientCookie) r7).containsAttribute("domain") == false) goto L32;
        if (r4.startsWith(".") == false) goto L30;
        int r5 = r4.indexOf(46, 1);
        if (r5 < 0) goto L17;
        if (r5 == (r4.length() - 1)) goto L17;
    L19:
        if (domainMatch(r10, r4) == false) goto L26;
        if (r10.substring(0, r10.length() - r4.length()).indexOf(46) != (-1)) goto L24;
        return;
    L24:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: effective host minus domain may not contain any dots");
    L26:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: effective host name does not domain-match domain attribute.");
    L17:
        if (r4.equals(".local") == true) goto L19;
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: the value contains no embedded dots and the value is not .local");
    L30:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2109: domain must start with a dot");
    L32:
        if (r7.getDomain().equals(r10) == false) goto L35;
        return;
    L35:
        throw new CookieRestrictionViolationException("Illegal domain attribute: \"" + r7.getDomain() + "\".Domain of origin: \"" + r10 + "\"");
    L37:
        throw new CookieRestrictionViolationException("Invalid cookie state: domain not specified");
    L39:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L41:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}
