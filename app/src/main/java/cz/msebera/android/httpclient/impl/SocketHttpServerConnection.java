package cz.msebera.android.httpclient.impl;

import cz.msebera.android.httpclient.HttpInetConnection;
import cz.msebera.android.httpclient.impl.io.SocketInputBuffer;
import cz.msebera.android.httpclient.impl.io.SocketOutputBuffer;
import cz.msebera.android.httpclient.io.SessionInputBuffer;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SocketHttpServerConnection extends AbstractHttpServerConnection implements HttpInetConnection {
    private volatile boolean open;
    private volatile Socket socket;

    public SocketHttpServerConnection() {
        this.socket = null;
    }

    private static void formatAddress(StringBuilder r3, SocketAddress r4) {
        if ((r4 instanceof InetSocketAddress) == false) goto L10;
        InetSocketAddress r5 = (InetSocketAddress) r4;
        if (r5.getAddress() == null) goto L7;
        Object r6 = r5.getAddress().getHostAddress();
    L8:
        r3.append(r6);
        r3.append(':');
        r3.append(r5.getPort());
        return;
    L7:
        r6 = r5.getAddress();
        goto L8
    L10:
        r3.append(r4);
    }

    protected void assertNotOpen() {
        Asserts.check(!this.open, "Connection is already open");
    }

    @Override // cz.msebera.android.httpclient.impl.AbstractHttpServerConnection
    protected void assertOpen() {
        Asserts.check(this.open, "Connection is not open");
    }

    protected void bind(Socket r3, HttpParams r4) throws IOException {
        Args.notNull(r3, "Socket");
        Args.notNull(r4, "HTTP parameters");
        this.socket = r3;
        int r5 = r4.getIntParameter("http.socket.buffer-size", -1);
        init(createSessionInputBuffer(r3, r5, r4), createSessionOutputBuffer(r3, r5, r4), r4);
        this.open = true;
    }

    @Override // cz.msebera.android.httpclient.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.open == true) goto L5;
        return;
    L5:
        this.open = false;
        this.open = false;
        Socket r3 = this.socket;
        doFlush();     // Catch: Throwable -> L9
        r3.shutdownOutput();     // Catch: Throwable -> L9 IOException -> L16 Throwable -> L17
    L11:
        r3.shutdownInput();     // Catch: Throwable -> L9 Throwable -> L17
    L12:
        r3.close();
        return;
    L9:
        th = move-exception;
        r3.close();
        throw th;
    }

    protected SessionInputBuffer createSessionInputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        return new SocketInputBuffer(r3, r4, r5);
    }

    protected SessionOutputBuffer createSessionOutputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        return new SocketOutputBuffer(r3, r4, r5);
    }

    @Override // cz.msebera.android.httpclient.HttpInetConnection
    public InetAddress getLocalAddress() {
        if (this.socket != null) goto L5;
        return null;
    L5:
        return this.socket.getLocalAddress();
    }

    @Override // cz.msebera.android.httpclient.HttpInetConnection
    public int getLocalPort() {
        if (this.socket != null) goto L5;
        return -1;
    L5:
        return this.socket.getLocalPort();
    }

    @Override // cz.msebera.android.httpclient.HttpInetConnection
    public InetAddress getRemoteAddress() {
        if (this.socket != null) goto L5;
        return null;
    L5:
        return this.socket.getInetAddress();
    }

    @Override // cz.msebera.android.httpclient.HttpInetConnection
    public int getRemotePort() {
        if (this.socket != null) goto L5;
        return -1;
    L5:
        return this.socket.getPort();
    }

    protected Socket getSocket() {
        return this.socket;
    }

    @Override // cz.msebera.android.httpclient.HttpConnection
    public int getSocketTimeout() {
        if (this.socket != null) goto L8;
    L6:
        return -1;
    L8:
        return this.socket.getSoTimeout();
    }

    @Override // cz.msebera.android.httpclient.HttpConnection
    public boolean isOpen() {
        return this.open;
    }

    @Override // cz.msebera.android.httpclient.HttpConnection
    public void setSocketTimeout(int r3) {
        assertOpen();
        if (this.socket == null) goto L9;
        this.socket.setSoTimeout(r3);     // Catch: SocketException -> L6
        return;
    L10:
        return;
    }

    @Override // cz.msebera.android.httpclient.HttpConnection
    public void shutdown() throws IOException {
        this.open = false;
        Socket r3 = this.socket;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    public String toString() {
        if (this.socket == null) goto L11;
        StringBuilder r3 = new StringBuilder();
        SocketAddress r4 = this.socket.getRemoteSocketAddress();
        SocketAddress r5 = this.socket.getLocalSocketAddress();
        if (r4 == null) goto L9;
        if (r5 == null) goto L9;
        formatAddress(r3, r5);
        r3.append("<->");
        formatAddress(r3, r4);
    L9:
        return r3.toString();
    L11:
        return super.toString();
    }
}
