package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.conn.util.PublicSuffixMatcher;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class PublicSuffixFilter implements CookieAttributeHandler {
    private Collection<String> exceptions;
    private PublicSuffixMatcher matcher;
    private Collection<String> suffixes;
    private final CookieAttributeHandler wrapped;

    public PublicSuffixFilter(CookieAttributeHandler r3) {
        this.wrapped = r3;
    }

    private boolean isForPublicSuffix(Cookie r4) {
        if (this.matcher != null) goto L6;
        this.matcher = new PublicSuffixMatcher(this.suffixes, this.exceptions);
    L6:
        return this.matcher.matches(r4.getDomain());
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        if (isForPublicSuffix(r3) == false) goto L7;
        return false;
    L7:
        return this.wrapped.match(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        this.wrapped.parse(r3, r4);
    }

    public void setExceptions(Collection<String> r3) {
        this.exceptions = r3;
        this.matcher = null;
    }

    public void setPublicSuffixes(Collection<String> r3) {
        this.suffixes = r3;
        this.matcher = null;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        this.wrapped.validate(r3, r4);
    }
}
