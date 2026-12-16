package org.chromium.net;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketImpl;

/* JADX INFO: loaded from: classes7.dex */
final class zza extends SocketImpl {
    @Override // java.net.SocketImpl
    protected final void accept(SocketImpl r3) {
        throw new RuntimeException("accept not implemented");
    }

    @Override // java.net.SocketImpl
    protected final int available() {
        throw new RuntimeException("accept not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void bind(InetAddress r3, int r4) {
        throw new RuntimeException("accept not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void close() {
    }

    @Override // java.net.SocketImpl
    protected final void connect(String r3, int r4) {
        throw new RuntimeException("connect not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void create(boolean r3) {
    }

    @Override // java.net.SocketImpl
    protected final InputStream getInputStream() {
        throw new RuntimeException("getInputStream not implemented");
    }

    @Override // java.net.SocketOptions
    public final Object getOption(int r3) {
        throw new RuntimeException("getOption not implemented");
    }

    @Override // java.net.SocketImpl
    protected final OutputStream getOutputStream() {
        throw new RuntimeException("getOutputStream not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void listen(int r3) {
        throw new RuntimeException("listen not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void sendUrgentData(int r3) {
        throw new RuntimeException("sendUrgentData not implemented");
    }

    @Override // java.net.SocketOptions
    public final void setOption(int r3, Object r4) {
        throw new RuntimeException("setOption not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void connect(InetAddress r3, int r4) {
        throw new RuntimeException("connect not implemented");
    }

    @Override // java.net.SocketImpl
    protected final void connect(SocketAddress r3, int r4) {
        throw new RuntimeException("connect not implemented");
    }
}
