package com.malmstein.fenster.nanohttpd.core.protocols.http.sockets;

import com.malmstein.fenster.nanohttpd.core.util.IFactoryThrowing;
import java.io.IOException;
import java.net.ServerSocket;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultServerSocketFactory implements IFactoryThrowing<ServerSocket, IOException> {
    public DefaultServerSocketFactory() {
    }

    public ServerSocket a() {
        return new ServerSocket();
    }

    @Override // com.malmstein.fenster.nanohttpd.core.util.IFactoryThrowing
    public /* bridge */ /* synthetic */ Object create() {
        return a();
    }
}
