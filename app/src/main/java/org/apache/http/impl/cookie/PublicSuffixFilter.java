package org.apache.http.impl.cookie;

import androidx.webkit.ProxyConfig;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.apache.http.client.utils.Punycode;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
public class PublicSuffixFilter implements CookieAttributeHandler {
    private Set<String> exceptions;
    private Set<String> suffixes;
    private final CookieAttributeHandler wrapped;

    public PublicSuffixFilter(CookieAttributeHandler r3) {
        this.wrapped = r3;
    }

    private boolean isForPublicSuffix(Cookie r6) {
        String r7 = r6.getDomain();
        if (r7.startsWith(".") == false) goto L5;
        r7 = r7.substring(1);
    L5:
        String r8 = Punycode.toUnicode(r7);
        Set<String> r3 = this.exceptions;
        if (r3 == null) goto L11;
        if (r3.contains(r8) == false) goto L11;
        return false;
    L11:
        if (this.suffixes != null) goto L14;
        return false;
    L14:
        if (this.suffixes.contains(r8) == true) goto L15;
        if (r8.startsWith("*.") == false) goto L19;
        r8 = r8.substring(2);
    L19:
        int r4 = r8.indexOf(46);
        if (r4 == (-1)) goto L24;
        r8 = ProxyConfig.MATCH_ALL_SCHEMES + r8.substring(r4);
        if (r8.length() > 0) goto L14;
    L24:
        return false;
    L15:
        return true;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (isForPublicSuffix(r3) == false) goto L7;
        return false;
    L7:
        return this.wrapped.match(r3, r4);
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        this.wrapped.parse(r3, r4);
    }

    public void setExceptions(Collection<String> r3) {
        this.exceptions = new HashSet(r3);
    }

    public void setPublicSuffixes(Collection<String> r3) {
        this.suffixes = new HashSet(r3);
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        this.wrapped.validate(r3, r4);
    }
}
