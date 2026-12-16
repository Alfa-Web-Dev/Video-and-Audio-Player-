package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.SchemePortResolver;
import cz.msebera.android.httpclient.conn.UnsupportedSchemeException;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultSchemePortResolver implements SchemePortResolver {
    public static final DefaultSchemePortResolver INSTANCE = null;

    static {
        INSTANCE = new DefaultSchemePortResolver();
    }

    public DefaultSchemePortResolver() {
    }

    @Override // cz.msebera.android.httpclient.conn.SchemePortResolver
    public int resolve(HttpHost r3) throws UnsupportedSchemeException {
        Args.notNull(r3, "HTTP host");
        int r4 = r3.getPort();
        if (r4 <= 0) goto L5;
        return r4;
    L5:
        String r5 = r3.getSchemeName();
        if (r5.equalsIgnoreCase("http") == false) goto L10;
        return 80;
    L10:
        if (r5.equalsIgnoreCase("https") == false) goto L14;
        return 443;
    L14:
        throw new UnsupportedSchemeException(r5 + " protocol is not supported");
    }
}
