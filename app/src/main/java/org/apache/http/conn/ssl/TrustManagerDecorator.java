package org.apache.http.conn.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes7.dex */
class TrustManagerDecorator implements X509TrustManager {
    private final X509TrustManager trustManager;
    private final TrustStrategy trustStrategy;

    TrustManagerDecorator(X509TrustManager r3, TrustStrategy r4) {
        this.trustManager = r3;
        this.trustStrategy = r4;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        this.trustManager.checkClientTrusted(r3, r4);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] r3, String r4) throws CertificateException {
        if (this.trustStrategy.isTrusted(r3, r4) == true) goto L6;
        this.trustManager.checkServerTrusted(r3, r4);
        return;
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return this.trustManager.getAcceptedIssuers();
    }
}
