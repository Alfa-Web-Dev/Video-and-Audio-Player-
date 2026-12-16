package org.apache.http.conn.ssl;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class AllowAllHostnameVerifier extends AbstractVerifier {
    public AllowAllHostnameVerifier() {
    }

    public final String toString() {
        return "ALLOW_ALL";
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, String[] r4, String[] r5) {
    }
}
