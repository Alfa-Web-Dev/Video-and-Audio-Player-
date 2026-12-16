package cz.msebera.android.httpclient.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes6.dex */
public interface TrustStrategy {
    boolean isTrusted(X509Certificate[] r3, String r4) throws CertificateException;
}
