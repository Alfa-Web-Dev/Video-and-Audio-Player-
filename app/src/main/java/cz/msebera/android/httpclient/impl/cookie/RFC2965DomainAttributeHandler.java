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
import cz.msebera.android.httpclient.util.Args;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RFC2965DomainAttributeHandler implements CommonCookieAttributeHandler {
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

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "domain";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        String r5 = r4.getHost().toLowerCase(Locale.ROOT);
        String r6 = r3.getDomain();
        if (domainMatch(r5, r6) == true) goto L6;
        return false;
    L6:
        if (r5.substring(0, r5.length() - r6.length()).indexOf(46) != (-1)) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (r4 == null) goto L14;
        if (r4.trim().isEmpty() == true) goto L12;
        String r5 = r4.toLowerCase(Locale.ROOT);
        if (r4.startsWith(".") == true) goto L9;
        r5 = '.' + r5;
    L9:
        r3.setDomain(r5);
        return;
    L12:
        throw new MalformedCookieException("Blank value for domain attribute");
    L14:
        throw new MalformedCookieException("Missing value for domain attribute");
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r7, CookieOrigin r8) throws MalformedCookieException {
        Args.notNull(r7, "Cookie");
        Args.notNull(r8, "Cookie origin");
        String r9 = r8.getHost();
        Locale r3 = Locale.ROOT;
        String r10 = r9.toLowerCase(r3);
        if (r7.getDomain() == null) goto L35;
        String r4 = r7.getDomain().toLowerCase(r3);
        if ((r7 instanceof ClientCookie) == false) goto L30;
        if (((ClientCookie) r7).containsAttribute("domain") == false) goto L30;
        if (r4.startsWith(".") == false) goto L28;
        int r5 = r4.indexOf(46, 1);
        if (r5 < 0) goto L15;
        if (r5 == (r4.length() - 1)) goto L15;
    L17:
        if (domainMatch(r10, r4) == false) goto L24;
        if (r10.substring(0, r10.length() - r4.length()).indexOf(46) != (-1)) goto L22;
        return;
    L22:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: effective host minus domain may not contain any dots");
    L24:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: effective host name does not domain-match domain attribute.");
    L15:
        if (r4.equals(".local") == true) goto L17;
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2965: the value contains no embedded dots and the value is not .local");
    L28:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7.getDomain() + "\" violates RFC 2109: domain must start with a dot");
    L30:
        if (r7.getDomain().equals(r10) == false) goto L33;
        return;
    L33:
        throw new CookieRestrictionViolationException("Illegal domain attribute: \"" + r7.getDomain() + "\".Domain of origin: \"" + r10 + "\"");
    L35:
        throw new CookieRestrictionViolationException("Invalid cookie state: domain not specified");
    }
}
