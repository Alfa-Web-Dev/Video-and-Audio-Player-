package androidx.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class UdpDataSource extends BaseDataSource {
    public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
    public static final int DEFAULT_SOCKET_TIMEOUT_MILLIS = 8000;
    public static final int UDP_PORT_UNSET = -1;

    @Nullable
    private InetAddress address;

    @Nullable
    private MulticastSocket multicastSocket;
    private boolean opened;
    private final DatagramPacket packet;
    private final byte[] packetBuffer;
    private int packetRemaining;

    @Nullable
    private DatagramSocket socket;
    private final int socketTimeoutMillis;

    @Nullable
    private Uri uri;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable r3, int r4) {
            super(r3, r4);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.uri = null;
        MulticastSocket r3 = this.multicastSocket;
        if (r3 != null) goto L14;
    L6:
        DatagramSocket r4 = this.socket;
        if (r4 == null) goto L9;
        r4.close();
        this.socket = null;
    L9:
        this.address = null;
        this.packetRemaining = 0;
        if (this.opened == false) goto L16;
        this.opened = false;
        transferEnded();
        return;
    L16:
        return;
    L14:
        r3.leaveGroup((InetAddress) Preconditions.t(this.address));     // Catch: IOException -> L13
    L5:
        this.multicastSocket = null;
        goto L6
    }

    public int getLocalPort() {
        DatagramSocket r3 = this.socket;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.getLocalPort();
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        return this.uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r4) throws UdpDataSourceException {
        Uri r3 = r4.uri;
        this.uri = r3;
        String r5 = (String) Preconditions.t(r3.getHost());
        int r6 = this.uri.getPort();
        transferInitializing(r4);
        this.address = InetAddress.getByName(r5);     // Catch: IOException -> L6 SecurityException -> L8
        InetSocketAddress r7 = new InetSocketAddress(this.address, r6);     // Catch: IOException -> L6 SecurityException -> L8
        if (this.address.isMulticastAddress() == false) goto L10;
        MulticastSocket r8 = new MulticastSocket(r7);     // Catch: IOException -> L6 SecurityException -> L8
        this.multicastSocket = r8;     // Catch: IOException -> L6 SecurityException -> L8
        r8.joinGroup(this.address);     // Catch: IOException -> L6 SecurityException -> L8
        this.socket = this.multicastSocket;     // Catch: IOException -> L6 SecurityException -> L8
    L11:
        this.socket.setSoTimeout(this.socketTimeoutMillis);     // Catch: IOException -> L6 SecurityException -> L8
        this.opened = true;
        transferStarted(r4);
        return -1;
    L10:
        this.socket = new DatagramSocket(r7);     // Catch: IOException -> L6 SecurityException -> L8
    L6:
        e = move-exception;
        throw new UdpDataSourceException(e, 2001);
    L8:
        e = move-exception;
        throw new UdpDataSourceException(e, 2006);
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r3, int r4, int r5) throws UdpDataSourceException {
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (this.packetRemaining == 0) goto L19;
    L17:
        int r6 = this.packet.getLength();
        int r7 = this.packetRemaining;
        int r8 = Math.min(r7, r5);
        System.arraycopy(this.packetBuffer, r6 - r7, r3, r4, r8);
        this.packetRemaining -= r8;
        return r8;
    L19:
        ((DatagramSocket) Preconditions.t(this.socket)).receive(this.packet);     // Catch: IOException -> L9 SocketTimeoutException -> L11
        int r9 = this.packet.getLength();
        this.packetRemaining = r9;
        bytesTransferred(r9);
        goto L17
    L11:
        e = move-exception;
        throw new UdpDataSourceException(e, 2002);
    L9:
        e = move-exception;
        throw new UdpDataSourceException(e, 2001);
    }

    public UdpDataSource(int r3) {
        this(r3, 8000);
    }

    public UdpDataSource(int r3, int r4) {
        super(true);
        this.socketTimeoutMillis = r4;
        byte[] r5 = new byte[r3];
        this.packetBuffer = r5;
        this.packet = new DatagramPacket(r5, 0, r3);
    }
}
