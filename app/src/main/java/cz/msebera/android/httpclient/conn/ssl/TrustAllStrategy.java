package cz.msebera.android.httpclient.conn.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes6.dex */
public class TrustAllStrategy implements TrustStrategy {
    public static final TrustAllStrategy INSTANCE = null;

    static {
        INSTANCE = new TrustAllStrategy();
    }

    public TrustAllStrategy() {
    }

    @Override // cz.msebera.android.httpclient.ssl.TrustStrategy
    public boolean isTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        return true;
    }
}
