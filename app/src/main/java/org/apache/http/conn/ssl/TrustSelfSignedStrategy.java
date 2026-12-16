package org.apache.http.conn.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes7.dex */
public class TrustSelfSignedStrategy implements TrustStrategy {
    public TrustSelfSignedStrategy() {
    }

    @Override // org.apache.http.conn.ssl.TrustStrategy
    public boolean isTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        if (r3.length != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
