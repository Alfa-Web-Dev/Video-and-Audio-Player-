package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes5.dex */
public final class UdpDataSource implements DataSource {
    public static final int DEAFULT_SOCKET_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
    private InetAddress address;
    private final TransferListener<? super UdpDataSource> listener;
    private MulticastSocket multicastSocket;
    private boolean opened;
    private final DatagramPacket packet;
    private final byte[] packetBuffer;
    private int packetRemaining;
    private DatagramSocket socket;
    private InetSocketAddress socketAddress;
    private final int socketTimeoutMillis;
    private Uri uri;

    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException r3) {
            super(r3);
        }
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> r3) {
        this(r3, 2000);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() {
        this.uri = null;
        MulticastSocket r3 = this.multicastSocket;
        if (r3 != null) goto L16;
    L6:
        DatagramSocket r4 = this.socket;
        if (r4 == null) goto L9;
        r4.close();
        this.socket = null;
    L9:
        this.address = null;
        this.socketAddress = null;
        this.packetRemaining = 0;
        if (this.opened == false) goto L18;
        this.opened = false;
        TransferListener<? super UdpDataSource> r5 = this.listener;
        if (r5 == null) goto L19;
        r5.onTransferEnd(this);
        return;
    L19:
        return;
    L18:
        return;
    L16:
        r3.leaveGroup(this.address);     // Catch: IOException -> L15
    L5:
        this.multicastSocket = null;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r4) throws UdpDataSourceException {
        Uri r3 = r4.uri;
        this.uri = r3;
        String r5 = r3.getHost();
        int r6 = this.uri.getPort();
        this.address = InetAddress.getByName(r5);     // Catch: IOException -> L6
        this.socketAddress = new InetSocketAddress(this.address, r6);     // Catch: IOException -> L6
        if (this.address.isMulticastAddress() == false) goto L8;
        MulticastSocket r7 = new MulticastSocket(this.socketAddress);     // Catch: IOException -> L6
        this.multicastSocket = r7;     // Catch: IOException -> L6
        r7.joinGroup(this.address);     // Catch: IOException -> L6
        this.socket = this.multicastSocket;     // Catch: IOException -> L6
    L20:
        this.socket.setSoTimeout(this.socketTimeoutMillis);     // Catch: SocketException -> L15
        this.opened = true;
        TransferListener<? super UdpDataSource> r8 = this.listener;
        if (r8 == null) goto L23;
        r8.onTransferStart(this, r4);
        return -1;
    L23:
        return -1;
    L15:
        e = move-exception;
        throw new UdpDataSourceException(e);
    L8:
        this.socket = new DatagramSocket(this.socketAddress);     // Catch: IOException -> L6
    L6:
        e = move-exception;
        throw new UdpDataSourceException(e);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws UdpDataSourceException {
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (this.packetRemaining == 0) goto L16;
    L14:
        int r6 = this.packet.getLength();
        int r7 = this.packetRemaining;
        int r8 = Math.min(r7, r5);
        System.arraycopy(this.packetBuffer, r6 - r7, r3, r4, r8);
        this.packetRemaining -= r8;
        return r8;
    L16:
        this.socket.receive(this.packet);     // Catch: IOException -> L11
        int r9 = this.packet.getLength();
        this.packetRemaining = r9;
        TransferListener<? super UdpDataSource> r10 = this.listener;
        if (r10 == null) goto L14;
        r10.onBytesTransferred(this, r9);
    L11:
        e = move-exception;
        throw new UdpDataSourceException(e);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> r3, int r4) {
        this(r3, r4, 8000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> r3, int r4, int r5) {
        this.listener = r3;
        this.socketTimeoutMillis = r5;
        byte[] r6 = new byte[r4];
        this.packetBuffer = r6;
        this.packet = new DatagramPacket(r6, 0, r4);
    }
}
