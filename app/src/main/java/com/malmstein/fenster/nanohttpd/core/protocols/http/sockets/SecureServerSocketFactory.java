package com.malmstein.fenster.nanohttpd.core.protocols.http.sockets;

import com.malmstein.fenster.nanohttpd.core.util.IFactoryThrowing;
import java.io.IOException;
import java.net.ServerSocket;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class SecureServerSocketFactory implements IFactoryThrowing<ServerSocket, IOException> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLServerSocketFactory f50732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f50733b;

    public ServerSocket a() {
        SSLServerSocket r3 = (SSLServerSocket) this.f50732a.createServerSocket();
        String[] r4 = this.f50733b;
        if (r4 == null) goto L5;
        r3.setEnabledProtocols(r4);
    L6:
        r3.setUseClientMode(false);
        r3.setWantClientAuth(false);
        r3.setNeedClientAuth(false);
        return r3;
    L5:
        r3.setEnabledProtocols(r3.getSupportedProtocols());
        goto L6
    }

    @Override // com.malmstein.fenster.nanohttpd.core.util.IFactoryThrowing
    public /* bridge */ /* synthetic */ Object create() {
        return a();
    }
}
