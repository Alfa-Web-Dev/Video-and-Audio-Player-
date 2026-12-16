package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C4H extends C9I {
    public static String[] A09;
    public int A00;
    public Uri A01;
    public DatagramSocket A02;
    public InetAddress A03;
    public MulticastSocket A04;
    public boolean A05;
    public final int A06;
    public final DatagramPacket A07;
    public final byte[] A08;

    static {
        A09 = new String[]{"CN17V", "lvI4HNIzNw9ZxUQ", "KgrsSfXXcMTStuPh5XP5197CdqVIF7JF", "SoW2AbKUcZgIY5NQfheNhM7hbEILNMeg", "PQqz", "7uExNrAG6O8snQ5", "6WrnadJ7cgwT8WKJRtugctbFj35atbfV", "JjtLt7ec"};
    }

    public C4H() {
        this(2000);
    }

    public C4H(int r3) {
        this(r3, 8000);
    }

    public C4H(int r4, int r5) {
        super(true);
        this.A06 = r5;
        this.A08 = new byte[r4];
        this.A07 = new DatagramPacket(this.A08, 0, r4);
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final Uri AA2() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final long AHw(NX r4) throws C1239Sv {
        this.A01 = r4.A06;
        String r3 = (String) AbstractC1062Ln.A01(this.A01.getHost());
        int r5 = this.A01.getPort();
        A0G(r4);
        this.A03 = InetAddress.getByName(r3);     // Catch: IOException -> L10 SecurityException -> L13
        InetSocketAddress r6 = new InetSocketAddress(this.A03, r5);     // Catch: IOException -> L10 SecurityException -> L13
        if (this.A03.isMulticastAddress() == false) goto L7;
        this.A04 = new MulticastSocket(r6);     // Catch: IOException -> L10 SecurityException -> L13
        this.A04.joinGroup(this.A03);     // Catch: IOException -> L10 SecurityException -> L13
        this.A02 = this.A04;     // Catch: IOException -> L10 SecurityException -> L13
    L6:
        this.A02.setSoTimeout(this.A06);     // Catch: IOException -> L10 SecurityException -> L13
        this.A05 = true;
        A0H(r4);
        return -1;
    L7:
        this.A02 = new DatagramSocket(r6);     // Catch: IOException -> L10 SecurityException -> L13
    L10:
        e = move-exception;
        throw new C1239Sv(e, 2001);
    L13:
        e = move-exception;
        throw new C1239Sv(e, 2006);
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void close() {
        this.A01 = null;
        if (this.A04 == null) goto L7;
        this.A04.leaveGroup((InetAddress) AbstractC1062Ln.A01(this.A03));     // Catch: IOException -> L17
    L5:
        this.A04 = null;
    L7:
        if (this.A02 == null) goto L9;
        this.A02.close();
        this.A02 = null;
    L9:
        this.A03 = null;
        this.A00 = 0;
        if (this.A05 == false) goto L20;
        this.A05 = false;
        if (A09[0].length() == 12) goto L16;
        String[] r3 = A09;
        r3[3] = "7OW2UHI4X8QIyIdt0fQTr7Zr625oc0Pz";
        r3[6] = "F9DjBJwjomQHAZVqi4v49t3ICFKVnxcZ";
        A0E();
        return;
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.KR
    public final int read(byte[] r4, int r5, int r6) throws C1239Sv {
        if (r6 != 0) goto L6;
        return 0;
    L6:
        if (this.A00 == 0) goto L17;
    L15:
        int r3 = this.A07.getLength() - this.A00;
        int packetOffset = this.A00;
        int bytesToRead = Math.min(packetOffset, r6);
        System.arraycopy(this.A08, r3, r4, r5, bytesToRead);
        int packetOffset2 = this.A00;
        this.A00 = packetOffset2 - bytesToRead;
        return bytesToRead;
    L17:
        ((DatagramSocket) AbstractC1062Ln.A01(this.A02)).receive(this.A07);     // Catch: IOException -> L8 SocketTimeoutException -> L11
        this.A00 = this.A07.getLength();
        A0F(this.A00);
        goto L15
    L11:
        e = move-exception;
        throw new C1239Sv(e, 2002);
    L8:
        e = move-exception;
        throw new C1239Sv(e, 2001);
    }
}
