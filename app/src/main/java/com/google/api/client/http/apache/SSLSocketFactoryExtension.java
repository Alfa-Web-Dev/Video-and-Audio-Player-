package com.google.api.client.http.apache;

import java.net.Socket;
import javax.net.ssl.SSLSocket;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
final class SSLSocketFactoryExtension extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.net.ssl.SSLSocketFactory f35291a;

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() {
        return this.f35291a.createSocket();
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket r3, String r4, int r5, boolean r6) {
        SSLSocket r7 = (SSLSocket) this.f35291a.createSocket(r3, r4, r5, r6);
        getHostnameVerifier().verify(r4, r7);
        return r7;
    }
}
