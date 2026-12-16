package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class StrictHostnameVerifier extends AbstractVerifier {
    public StrictHostnameVerifier() {
    }

    public final String toString() {
        return "STRICT";
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(String r3, String[] r4, String[] r5) throws SSLException {
        verify(r3, r4, r5, true);
    }
}
