package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class T0 extends NQ {
    public static byte[] A02;
    public final int A00;
    public final NX A01;

    static {
        A06();
    }

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A02 = new byte[]{-69, -60, -67, -71, -54, -52, -67, -48, -52, -122, -126, -58, -57, -52, 120, -56, -67, -54, -59, -63, -52, -52, -67, -68, -122, -126};
    }

    public T0(NX r3, int r4, int r5) {
        super(A03(r4, r5));
        this.A01 = r3;
        this.A00 = r5;
    }

    public T0(IOException r3, NX r4, int r5, int r6) {
        super(r3, A03(r5, r6));
        this.A01 = r4;
        this.A00 = r6;
    }

    public T0(String r3, NX r4, int r5, int r6) {
        super(r3, A03(r5, r6));
        this.A01 = r4;
        this.A00 = r6;
    }

    public T0(String r3, IOException r4, NX r5, int r6, int r7) {
        super(r3, r4, A03(r6, r7));
        this.A01 = r5;
        this.A00 = r7;
    }

    public static int A03(int r3, int r4) {
        if (r3 == 2000) goto L5;
        return r3;
    L5:
        if (r4 != 1) goto L9;
        return 2001;
    L9:
        return r3;
    }

    public static T0 A04(final IOException r4, final NX r5, int r6) {
        String r3 = r4.getMessage();
        if ((r4 instanceof SocketTimeoutException) == false) goto L11;
        int errorCode = 2002;
    L6:
        if (errorCode != 2007) goto L18;
        return new C9E(r4, r5);
    L18:
        return new T0(r4, r5, errorCode, r6);
    L11:
        if ((r4 instanceof InterruptedIOException) == false) goto L13;
        errorCode = 1004;
        goto L6
    L13:
        if (r3 == null) goto L17;
        String r7 = AbstractC1335Wu.A01(r3);
        String message = A05(0, 26, 14);
        if (r7.matches(message) == false) goto L17;
        errorCode = 2007;
    L17:
        errorCode = 2001;
        goto L6
    }
}
