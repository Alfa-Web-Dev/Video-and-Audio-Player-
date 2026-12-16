package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CookieSpec;
import cz.msebera.android.httpclient.cookie.CookieSpecFactory;
import cz.msebera.android.httpclient.cookie.CookieSpecProvider;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class BestMatchSpecFactory implements CookieSpecFactory, CookieSpecProvider {
    private final CookieSpec cookieSpec;

    public BestMatchSpecFactory(String[] r3, boolean r4) {
        this.cookieSpec = new BestMatchSpec(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpecProvider
    public CookieSpec create(HttpContext r3) {
        return this.cookieSpec;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpecFactory
    public CookieSpec newInstance(HttpParams r4) {
        if (r4 == null) goto L10;
        Collection r3 = (Collection) r4.getParameter("http.protocol.cookie-datepatterns");
        if (r3 == null) goto L6;
        String[] r5 = (String[]) r3.toArray(new String[r3.size()]);
    L8:
        return new BestMatchSpec(r5, r4.getBooleanParameter("http.protocol.single-cookie-header", false));
    L6:
        r5 = null;
        goto L8
    L10:
        return new BestMatchSpec();
    }

    public BestMatchSpecFactory() {
        this(null, false);
    }
}
