package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2156m8 extends Enum<EnumC2156m8> {
    public static byte[] A00;
    public static String[] A01;
    public static volatile long A02;
    public static volatile long A03;
    public static volatile EnumC2156m8 A04;
    public static volatile EnumC2156m8 A05;
    public static final /* synthetic */ EnumC2156m8[] A06 = null;
    public static final EnumC2156m8 A07 = null;
    public static final EnumC2156m8 A08 = null;
    public static final EnumC2156m8 A09 = null;
    public static final EnumC2156m8 A0A = null;
    public static final EnumC2156m8 A0B = null;
    public static final EnumC2156m8 A0C = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 36);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {112, 101, 101, 116, 124, 97, 101, 116, 117, 110, 112, 127, 117, 110, 119, 112, 120, 125, 116, 117, 89, 76, 76, 93, 85, 72, 76, 93, 92, 71, 89, 86, 92, 71, 94, 93, 84, 84, 71, 90, 89, 91, 83, 71, 76, 87, 71, 84, 87, 91, 89, 84, 116, 97, 97, 112, 120, 101, 97, 112, 113, 106, 116, 123, 113, 106, 102, 96, 118, 118, 112, 112, 113, 112, 113, 119, 98, 98, 115, 123, 102, 98, 127, 120, 113, 56, 57, 34, 41, 51, 56, 55, 52, 58, 51, 50, 41, 63, 56, 41, 52, 63, 50, 41, 34, 57, 61, 51, 56, 104, 105, 114, 121, 99, 104, 103, 100, 106, 99, 98, 121, 105, 104, 121, 101, 106, 111, 99, 104, 114};
        if (A01[7].charAt(0) != 'j') goto L5;
        A01[3] = "SHM";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"oPqcTm20BoxIEQwqRq2w9mMrP", "3EkcZ4a0rGIsiHktRrpr81XlbmoCROuf", "AtD4bH5cXt4hw8G2t6Kd0osax7SQxJ2c", "gjl", "PUBpBHS6XmY5a3ZMXJuQoJxK0EDvtURf", "BvSssZJdK95GYCvUw8yv4pFiYtLUTAU", "lAq3CknrsRJ3LzBv8dUfjTxHcjpPifVj", "jJQg0mOA9ThJOW65gHBJqxZ17zJtti2b"};
        A01();
        A0A = new EnumC2156m8(A00(75, 10, 18), 0);
        A09 = new EnumC2156m8(A00(52, 23, 17), 1);
        A08 = new EnumC2156m8(A00(20, 32, 60), 2);
        A07 = new EnumC2156m8(A00(0, 20, 21), 3);
        A0B = new EnumC2156m8(A00(85, 24, 82), 4);
        A0C = new EnumC2156m8(A00(109, 21, 2), 5);
        A06 = A06();
    }

    public EnumC2156m8(String r3, int r4) {
        super(r3, r4);
    }

    public static synchronized void A02(EnumC2156m8 r3) {
        monitor-enter(EnumC2156m8.class);
        A04 = r3;     // Catch: Throwable -> L7
        A02 = System.currentTimeMillis();     // Catch: Throwable -> L7
        monitor-exit(EnumC2156m8.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void A03(EnumC2156m8 r3) {
        monitor-enter(EnumC2156m8.class);
        A05 = r3;     // Catch: Throwable -> L7
        A03 = System.currentTimeMillis();     // Catch: Throwable -> L7
        monitor-exit(EnumC2156m8.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean A04(EnumC2156m8 r3, EnumC2156m8 r4) {
        monitor-enter(EnumC2156m8.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (A04 != r3) goto L10;
        A04 = r4;     // Catch: Throwable -> L13
        A02 = System.currentTimeMillis();     // Catch: Throwable -> L13
        monitor-exit(EnumC2156m8.class);
        return true;
    L10:
        monitor-exit(EnumC2156m8.class);
        return false;
    }

    public static synchronized boolean A05(EnumC2156m8 r3, EnumC2156m8 r4) {
        monitor-enter(EnumC2156m8.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (A05 != r3) goto L10;
        A05 = r4;     // Catch: Throwable -> L13
        A03 = System.currentTimeMillis();     // Catch: Throwable -> L13
        monitor-exit(EnumC2156m8.class);
        return true;
    L10:
        monitor-exit(EnumC2156m8.class);
        return false;
    }

    public static /* synthetic */ EnumC2156m8[] A06() {
        return new EnumC2156m8[]{A0A, A09, A08, A07, A0B, A0C};
    }

    public static EnumC2156m8 valueOf(String r3) {
        return (EnumC2156m8) Enum.valueOf(EnumC2156m8.class, r3);
    }

    public static EnumC2156m8[] values() {
        return (EnumC2156m8[]) A06.clone();
    }
}
