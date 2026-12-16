package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2079kq {
    public static byte[] A03;
    public static String[] A04;
    public static final AtomicBoolean A05 = null;
    public C0951Hb A00;
    public String A01;
    public final C2402qC A02;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 91);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A03 = new byte[]{114, 125, 114, 127, 124, 116, 42, 33, 48, 51, 43, 54, 47, 59, 48, 61, 52, 33, 75, 93, 75, 75, 81, 87, 86, 71, 76, 81, 85, 93};
    }

    static {
        A04 = new String[]{"fwnF9NqGlDDvd3tmLjHzlBLQ0vKEWHbi", "JyVh64c57ZQhNNoyVwIaBwBMCWCp47TX", "NiVjB9zhlvCIBmozr5iuMf4XPmRpTykj", "aMEAUKQnrJbxe7", "r8tEg4U8ig5A4Tipsx9WF382DZkzVk0N", "", "NXFd2c7X4J9ga52f6GNSRbndM6EeYerJ", "Iv2mUp4tdjLGTNz"};
        A04();
        A05 = new AtomicBoolean(false);
    }

    public C2079kq() {
        this.A02 = new C2402qC(300000000000L, new C0959Hj(this));
    }

    public static InterfaceC2164mG A00(C0951Hb r4) {
        if (C2205mv.A1A(r4) == false) goto L6;
        String r5 = A01(18, 12, 67);
        String r3 = A01(6, 12, 63);
        return C2165mH.A01(new String[]{A01(0, 6, 104), r5, r3});
    L6:
        H9 r6 = C2165mH.A00();
        String[] r7 = A04;
        String r8 = r7[2];
        String r9 = r7[6];
        if (r8.charAt(0) != r9.charAt(0)) goto L9;
        A04[0] = "UkANKLN4N59lG96lj5R5seL3Uvk1PYyc";
        return r6;
    L9:
        throw new RuntimeException();
    }

    private void A02() {
        monitor-enter(this);
        C0951Hb r3 = this.A00;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r3 != null) goto L7;
        return;
    L7:
        String r4 = C2167mJ.A00().A01(r3, true).A05(A00(r3));
        monitor-enter(this);
        this.A01 = r4;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L15:
        th = move-exception;
        throw th;
    }

    public static void A03() {
        A05.set(true);
    }

    public static /* synthetic */ void A05(C2079kq r3) {
        r3.A02();
    }

    public final synchronized String A06(C0951Hb r3) {
        monitor-enter(this);
        this.A00 = r3;     // Catch: Throwable -> L15
        this.A00.A08().ADG();     // Catch: Throwable -> L15
        this.A00.A04().AEE(r3);     // Catch: Throwable -> L15
        if (this.A00.A07().ALF() == false) goto L6;
    L11:
        A02();     // Catch: Throwable -> L15
        this.A02.A04().A03();     // Catch: Throwable -> L15
        A05.set(false);     // Catch: Throwable -> L15
    L12:
        this.A02.A06();     // Catch: Throwable -> L15
        String r4 = this.A01;     // Catch: Throwable -> L15
        monitor-exit(this);
        return r4;
    L6:
        if (A05.get() == false) goto L10;
        if (C2205mv.A21(this.A00) == true) goto L11;
    L10:
        if (this.A01 != null) goto L12;
    L15:
        th = move-exception;
        throw th;
    }

    public final void A07() {
        this.A02.A05();
    }
}
