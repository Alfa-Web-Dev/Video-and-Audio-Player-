package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookieRestrictionViolationException;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class NetscapeDomainHandler extends BasicDomainHandler {
    public NetscapeDomainHandler() {
    }

    private static boolean isSpecialDomain(String r3) {
        String r4 = r3.toUpperCase(Locale.ROOT);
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

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicDomainHandler, cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "domain";
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicDomainHandler, cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        String r5 = r4.getHost();
        String r6 = r3.getDomain();
        if (r6 != null) goto L7;
        return false;
    L7:
        return r5.endsWith(r6);
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicDomainHandler, cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (TextUtils.isBlank(r4) == true) goto L7;
        r3.setDomain(r4);
        return;
    L7:
        throw new MalformedCookieException("Blank or null value for domain attribute");
    }

    @Override // cz.msebera.android.httpclient.impl.cookie.BasicDomainHandler, cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r4, CookieOrigin r5) throws MalformedCookieException {
        String r6 = r5.getHost();
        String r7 = r4.getDomain();
        if (r6.equals(r7) == true) goto L10;
        if (BasicDomainHandler.domainMatch(r7, r6) == true) goto L10;
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + r7 + "\". Domain of origin: \"" + r6 + "\"");
    L10:
        if (r6.contains(".") == false) goto L23;
        int r8 = new StringTokenizer(r7, ".").countTokens();
        if (isSpecialDomain(r7) == false) goto L19;
        if (r8 < 2) goto L17;
        return;
    L17:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7 + "\" violates the Netscape cookie specification for special domains");
    L19:
        if (r8 < 3) goto L22;
        return;
    L22:
        throw new CookieRestrictionViolationException("Domain attribute \"" + r7 + "\" violates the Netscape cookie specification");
    }
}
