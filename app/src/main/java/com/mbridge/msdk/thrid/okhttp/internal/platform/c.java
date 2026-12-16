package com.mbridge.msdk.thrid.okhttp.internal.platform;

import com.mbridge.msdk.thrid.okhttp.w;
import java.io.IOException;
import java.security.Provider;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes5.dex */
public class c extends g {
    private c() {
    }

    public static c h() {
        Class.forName("org.conscrypt.Conscrypt");     // Catch: ClassNotFoundException -> L8
        if (Conscrypt.isAvailable() == true) goto L6;
        return null;
    L6:
        return new c();
    L8:
        return null;
    }

    private Provider i() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocket r3, String r4, List<w> r5) throws IOException {
        if (Conscrypt.isConscrypt(r3) == false) goto L8;
        if (r4 == null) goto L6;
        Conscrypt.setUseSessionTickets(r3, true);
        Conscrypt.setHostname(r3, r4);
    L6:
        Conscrypt.setApplicationProtocols(r3, (String[]) g.a(r5).toArray(new String[0]));
        return;
    L8:
        super.a(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket r3) {
        if (Conscrypt.isConscrypt(r3) == false) goto L7;
        return Conscrypt.getApplicationProtocol(r3);
    L7:
        return super.b(r3);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public SSLContext e() {
        return SSLContext.getInstance("TLSv1.3", i());
    L4:
        e = move-exception;
        return SSLContext.getInstance("TLS", i());
    L8:
        throw new IllegalStateException("No TLS provider", e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocketFactory r3) {
        if (Conscrypt.isConscrypt(r3) == false) goto L6;
        Conscrypt.setUseEngineSocket(r3, true);
        return;
    }
}
