package com.mbridge.msdk.thrid.okhttp.internal.tls;

import com.mbridge.msdk.thrid.okhttp.internal.platform.g;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public c() {
    }

    public static c a(X509TrustManager r3) {
        return g.d().a(r3);
    }

    public abstract List<Certificate> a(List<Certificate> r3, String r4) throws SSLPeerUnverifiedException;
}
