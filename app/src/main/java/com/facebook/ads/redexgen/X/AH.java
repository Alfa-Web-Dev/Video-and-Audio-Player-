package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AH implements ZO {
    public static boolean A03;
    public static byte[] A04;
    public static final ZZ A05 = null;
    public static final String A06 = null;
    public long A00;
    public final ZY A01;
    public final InterfaceC1365Yb A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 53);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{127, -88, -85, -100, -94, -89, -96, 89, -89, -98, -79, -83, 89, -84, -78, -89, -100, 89, -102, -83, 89, -77, -57, -40, -47, -122, -57, -39, -122, -44, -43, -122, -39, -33, -44, -55, -50, -40, -43, -44, -49, -32, -57, -38, -49, -43, -44, -122, -39, -55, -50, -53, -54, -37, -46, -53, -54, -108, -122, -78, -57, -39, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -122, -76, -53, -34, -38, -122, -39, -33, -44, -55, -122, -57, -38, -122, -117, -54, -108, -51, -26, -33, -33, -22, -102, -32, -23, -20, -102, -97, -34, -102, -25, -29, -26, -26, -29, -19, -88, -14, -15, -43, -8, -15, -55, -20, -15, -20, -10, -21, -24, -25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.ZO
    public final synchronized void A7B(int r8) {
        monitor-enter(this);
        long r5 = ((long) r8) * 1000000;
    L15:
        th = move-exception;
        throw th;
    L5:
        if (A03 == false) goto L7;
        int r3 = 1;
    L8:
        long r6 = r5 * ((long) r3);     // Catch: Throwable -> L15
        long r4 = this.A02.A6L() + r6;     // Catch: Throwable -> L15
        if (this.A00 != 0) goto L11;
    L12:
        this.A00 = r4;     // Catch: Throwable -> L15
        notifyAll();     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L11:
        if (this.A00 <= r4) goto L13;
    L7:
        r3 = 1000;
        goto L8
    }

    static {
        A02();
        A06 = AH.class.getSimpleName();
        A05 = new AI();
        A03 = false;
    }

    public AH(ZY r3, InterfaceC1365Yb r4) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = 0;
        Thread scheduler = new Thread(new ZI(this));
        scheduler.start();
    }

    private void A01() {
    L2:
        monitor-enter(this);
        if (this.A00 != 0) goto L8;
        wait();     // Catch: InterruptedException -> L35 Throwable -> L31
    L6:
        monitor-exit(this);     // Catch: Throwable -> L31
        goto L2
    L8:
        long r5 = this.A02.A6L();     // Catch: Throwable -> L31
        if (r5 >= this.A00) goto L16;
        int millisToSleep = (int) ((this.A00 - r5) / 1000000);     // Catch: Throwable -> L31
        if (millisToSleep < 1) goto L16;
        String.format(Locale.US, A00(92, 20, 69), new Object[]{Integer.valueOf(millisToSleep)});     // Catch: Throwable -> L31
        long current = millisToSleep;
        this.A02.ALN(this, current);     // Catch: InterruptedException -> L34 Throwable -> L31
    L14:
        monitor-exit(this);     // Catch: Throwable -> L31
    L16:
        this.A00 = 0;     // Catch: Throwable -> L31
        monitor-exit(this);     // Catch: Throwable -> L31
        this.A01.AK7();
        long r8 = this.A02.A6L();
        if (0 != 0) goto L21;
        monitor-enter(this);
        if (this.A00 >= r8) goto L26;
        String.format(Locale.US, A00(21, 71, 49), new Object[]{Long.valueOf(r8), Long.valueOf(this.A00)});     // Catch: Throwable -> L28
        this.A00 = 0;     // Catch: Throwable -> L28
    L26:
        monitor-exit(this);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L21:
        throw new NullPointerException(A00(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 13, 78));
    L31:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void A03(AH r3) {
        r3.A01();
        throw null;
    }

    @Override // com.facebook.ads.redexgen.X.ZO
    public final synchronized void A7C() {
        monitor-enter(this);
        this.A00 = this.A02.A6L();     // Catch: Throwable -> L6
        String r3 = A00(0, 21, 4) + this.A00;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
