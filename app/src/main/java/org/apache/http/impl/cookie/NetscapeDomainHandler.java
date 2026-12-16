package org.apache.http.impl.cookie;

import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NetscapeDomainHandler extends BasicDomainHandler {
    public NetscapeDomainHandler() {
    }

    private static boolean isSpecialDomain(String r3) {
        String r4 = r3.toUpperCase(Locale.ENGLISH);
        if (r4.endsWith(".COM") == false) goto L5;
        return true;
    L5:
        if (r4.endsWith(".EDU") == false) goto L7;
        return true;
    L7:
        if (r4.endsWith(".NET") == false) goto L9;
        return true;
    L9:
        if (r4.endsWith(".GOV") == false) goto L11;
        return true;
    L11:
        if (r4.endsWith(".MIL") == false) goto L13;
        return true;
    L13:
        if (r4.endsWith(".ORG") == false) goto L15;
        return true;
    L15:
        if (r4.endsWith(".INT") == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        String r5 = r4.getHost();
        String r6 = r3.getDomain();
        if (r6 != null) goto L9;
        return false;
    L9:
        return r5.endsWith(r6);
    L11:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L13:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        super.validate(r3, r4);
        String r5 = r4.getHost();
        String r6 = r3.getDomain();
        if (r5.contains(".") == false) goto L16;
        int r7 = new StringTokenizer(r6, ".").countTokens();
        if (isSpecialDomain(r6) == false) goto L12;
        if (r7 < 2) goto L10;
        return;
    L10:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r6 + "\" violates the Netscape cookie specification for special domains");
    L12:
        if (r7 < 3) goto L15;
        return;
    L15:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r6 + "\" violates the Netscape cookie specification");
    }
}
