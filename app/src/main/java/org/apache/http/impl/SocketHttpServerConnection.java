package org.apache.http.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import org.apache.http.HttpInetConnection;
import org.apache.http.impl.io.SocketInputBuffer;
import org.apache.http.impl.io.SocketOutputBuffer;
import org.apache.http.io.SessionInputBuffer;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class SocketHttpServerConnection extends AbstractHttpServerConnection implements HttpInetConnection {
    private volatile boolean open;
    private volatile Socket socket;

    public SocketHttpServerConnection() {
        this.socket = null;
    }

    protected void assertNotOpen() {
        if (this.open == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Connection is already open");
    }

    @Override // org.apache.http.impl.AbstractHttpServerConnection
    protected void assertOpen() {
        if (this.open == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Connection is not open");
    }

    protected void bind(Socket r3, HttpParams r4) throws IOException {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        this.socket = r3;
        int r5 = HttpConnectionParams.getSocketBufferSize(r4);
        init(createHttpDataReceiver(r3, r5, r4), createHttpDataTransmitter(r3, r5, r4), r4);
        this.open = true;
        return;
    L7:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L9:
        throw new IllegalArgumentException("Socket may not be null");
    }

    @Override // org.apache.http.HttpConnection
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

    protected SessionInputBuffer createHttpDataReceiver(Socket r3, int r4, HttpParams r5) throws IOException {
        return createSessionInputBuffer(r3, r4, r5);
    }

    protected SessionOutputBuffer createHttpDataTransmitter(Socket r3, int r4, HttpParams r5) throws IOException {
        return createSessionOutputBuffer(r3, r4, r5);
    }

    protected SessionInputBuffer createSessionInputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        return new SocketInputBuffer(r3, r4, r5);
    }

    protected SessionOutputBuffer createSessionOutputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        return new SocketOutputBuffer(r3, r4, r5);
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getLocalAddress() {
        if (this.socket != null) goto L5;
        return null;
    L5:
        return this.socket.getLocalAddress();
    }

    @Override // org.apache.http.HttpInetConnection
    public int getLocalPort() {
        if (this.socket != null) goto L5;
        return -1;
    L5:
        return this.socket.getLocalPort();
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        if (this.socket != null) goto L5;
        return null;
    L5:
        return this.socket.getInetAddress();
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        if (this.socket != null) goto L5;
        return -1;
    L5:
        return this.socket.getPort();
    }

    protected Socket getSocket() {
        return this.socket;
    }

    @Override // org.apache.http.HttpConnection
    public int getSocketTimeout() {
        if (this.socket != null) goto L8;
    L6:
        return -1;
    L8:
        return this.socket.getSoTimeout();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        return this.open;
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int r3) {
        assertOpen();
        if (this.socket == null) goto L9;
        this.socket.setSoTimeout(r3);     // Catch: SocketException -> L6
        return;
    L10:
        return;
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        this.open = false;
        Socket r3 = this.socket;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }
}
