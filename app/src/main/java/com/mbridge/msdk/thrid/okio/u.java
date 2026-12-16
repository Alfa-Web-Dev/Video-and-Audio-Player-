package com.mbridge.msdk.thrid.okio;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f56937a = null;

    static {
        f56937a = Charset.forName("UTF-8");
    }

    public static int a(int r3) {
        int r4 = ((((-16777216) & r3) >>> 24) | ((16711680 & r3) >>> 8)) | ((65280 & r3) << 8);
        return ((r3 & 255) << 24) | r4;
    }

    public static short a(short r3) {
        int r4 = (65280 & r3) >>> 8;
        return (short) (((r3 & 255) << 8) | r4);
    }

    public static void a(long r4, long r6, long r8) {
        if ((r6 | r8) < 0) goto L10;
        if (r6 > r4) goto L10;
        if ((r4 - r6) < r8) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", new Object[]{Long.valueOf(r4), Long.valueOf(r6), Long.valueOf(r8)}));
    }

    public static void a(Throwable r3) {
        b(r3);
    }

    public static boolean a(byte[] r4, int r5, byte[] r6, int r7, int r8) {
        int r3 = 0;
    L3:
        if (r3 >= r8) goto L8;
        if (r4[r3 + r5] != r6[r3 + r7]) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private static <T extends Throwable> void b(Throwable r3) throws Throwable {
        throw r3;
    }
}
