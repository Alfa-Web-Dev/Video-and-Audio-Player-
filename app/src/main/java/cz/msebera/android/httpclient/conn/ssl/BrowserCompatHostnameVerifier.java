package cz.msebera.android.httpclient.conn.ssl;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class BrowserCompatHostnameVerifier extends AbstractVerifier {
    public static final BrowserCompatHostnameVerifier INSTANCE = null;

    static {
        INSTANCE = new BrowserCompatHostnameVerifier();
    }

    public BrowserCompatHostnameVerifier() {
    }

    public final String toString() {
        return "BROWSER_COMPATIBLE";
    }

    @Override // cz.msebera.android.httpclient.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, String[] r4, String[] r5) throws SSLException {
        verify(r3, r4, r5, false);
    }
}
