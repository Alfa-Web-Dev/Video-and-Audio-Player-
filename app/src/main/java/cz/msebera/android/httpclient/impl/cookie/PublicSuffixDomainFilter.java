package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.util.PublicSuffixList;
import cz.msebera.android.httpclient.conn.util.PublicSuffixMatcher;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class PublicSuffixDomainFilter implements CommonCookieAttributeHandler {
    private final CommonCookieAttributeHandler handler;
    private final Map<String, Boolean> localDomainMap;
    private final PublicSuffixMatcher publicSuffixMatcher;

    public PublicSuffixDomainFilter(CommonCookieAttributeHandler r3, PublicSuffixMatcher r4) {
        this.handler = (CommonCookieAttributeHandler) Args.notNull(r3, "Cookie handler");
        this.publicSuffixMatcher = (PublicSuffixMatcher) Args.notNull(r4, "Public suffix matcher");
        this.localDomainMap = createLocalDomainMap();
    }

    private static Map<String, Boolean> createLocalDomainMap() {
        ConcurrentHashMap r3 = new ConcurrentHashMap();
        Boolean r4 = Boolean.TRUE;
        r3.put(".localhost.", r4);
        r3.put(".test.", r4);
        r3.put(".local.", r4);
        r3.put(".local", r4);
        r3.put(".localdomain", r4);
        return r3;
    }

    public static CommonCookieAttributeHandler decorate(CommonCookieAttributeHandler r3, PublicSuffixMatcher r4) {
        Args.notNull(r3, "Cookie attribute handler");
        if (r4 != null) goto L5;
        return r3;
    L5:
        return new PublicSuffixDomainFilter(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return this.handler.getAttributeName();
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public boolean match(Cookie r5, CookieOrigin r6) {
        String r3 = r5.getDomain();
        if (r3 != null) goto L5;
        return false;
    L5:
        int r4 = r3.indexOf(46);
        if (r4 < 0) goto L13;
        String r7 = r3.substring(r4);
        if (this.localDomainMap.containsKey(r7) == true) goto L18;
        if (this.publicSuffixMatcher.matches(r3) == false) goto L18;
        return false;
    L18:
        return this.handler.match(r5, r6);
    L13:
        if (r3.equalsIgnoreCase(r6.getHost()) == true) goto L18;
        if (this.publicSuffixMatcher.matches(r3) == false) goto L18;
        return false;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        this.handler.parse(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        this.handler.validate(r3, r4);
    }

    public PublicSuffixDomainFilter(CommonCookieAttributeHandler r3, PublicSuffixList r4) {
        Args.notNull(r3, "Cookie handler");
        Args.notNull(r4, "Public suffix list");
        this.handler = r3;
        this.publicSuffixMatcher = new PublicSuffixMatcher(r4.getRules(), r4.getExceptions());
        this.localDomainMap = createLocalDomainMap();
    }
}
