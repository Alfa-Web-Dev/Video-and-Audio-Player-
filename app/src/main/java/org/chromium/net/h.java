package org.chromium.net;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.X509Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ List a(X509TrustManagerExtensions r3, X509Certificate[] r4, byte[] r5, byte[] r6, String r7, String r8) {
        return r3.checkServerTrusted(r4, r5, r6, r7, r8);
    }
}
