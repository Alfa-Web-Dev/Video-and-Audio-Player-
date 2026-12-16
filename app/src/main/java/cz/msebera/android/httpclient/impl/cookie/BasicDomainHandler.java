package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.util.InetAddressUtils;
import cz.msebera.android.httpclient.cookie.ClientCookie;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.CookieRestrictionViolationException;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicDomainHandler implements CommonCookieAttributeHandler {
    public BasicDomainHandler() {
    }

    static boolean domainMatch(String r3, String r4) {
        if (InetAddressUtils.isIPv4Address(r4) == false) goto L5;
    L19:
        return false;
    L5:
        if (InetAddressUtils.isIPv6Address(r4) == true) goto L19;
        if (r3.startsWith(".") == false) goto L11;
        r3 = r3.substring(1);
    L11:
        if (r4.endsWith(r3) == false) goto L19;
        int r5 = r4.length() - r3.length();
        if (r5 != 0) goto L15;
        return true;
    L15:
        if (r5 <= 1) goto L19;
        if (r4.charAt(r5 - 1) != '.') goto L19;
        return true;
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "domain";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r5, CookieOrigin r6) {
        Args.notNull(r5, "Cookie");
        Args.notNull(r6, "Cookie origin");
        String r7 = r6.getHost();
        String r3 = r5.getDomain();
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.startsWith(".") == false) goto L8;
        r3 = r3.substring(1);
    L8:
        String r4 = r3.toLowerCase(Locale.ROOT);
        if (r7.equals(r4) == false) goto L12;
        return true;
    L12:
        if ((r5 instanceof ClientCookie) == true) goto L14;
    L17:
        return false;
    L14:
        if (((ClientCookie) r5).containsAttribute("domain") == false) goto L17;
        return domainMatch(r4, r7);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (TextUtils.isBlank(r4) == true) goto L13;
        if (r4.endsWith(".") == false) goto L8;
        return;
    L8:
        if (r4.startsWith(".") == false) goto L10;
        r4 = r4.substring(1);
    L10:
        r3.setDomain(r4.toLowerCase(Locale.ROOT));
        return;
    L13:
        throw new MalformedCookieException("Blank or null value for domain attribute");
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r4, CookieOrigin r5) throws MalformedCookieException {
        Args.notNull(r4, "Cookie");
        Args.notNull(r5, "Cookie origin");
        String r6 = r5.getHost();
        String r7 = r4.getDomain();
        if (r7 == null) goto L13;
        if (r6.equals(r7) == false) goto L7;
        return;
    L7:
        if (domainMatch(r7, r6) == false) goto L10;
        return;
    L10:
        throw new CookieRestrictionViolationException("Illegal 'domain' attribute \"" + r7 + "\". Domain of origin: \"" + r6 + "\"");
    L13:
        throw new CookieRestrictionViolationException("Cookie 'domain' may not be null");
    }
}
