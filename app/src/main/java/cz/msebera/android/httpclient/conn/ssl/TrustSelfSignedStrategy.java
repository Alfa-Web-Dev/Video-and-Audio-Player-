package cz.msebera.android.httpclient.conn.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes6.dex */
public class TrustSelfSignedStrategy implements TrustStrategy {
    public static final TrustSelfSignedStrategy INSTANCE = null;

    static {
        INSTANCE = new TrustSelfSignedStrategy();
    }

    public TrustSelfSignedStrategy() {
    }

    @Override // cz.msebera.android.httpclient.ssl.TrustStrategy
    public boolean isTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        if (r3.length != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
