package com.pgl.ssdk;

import androidx.media3.muxer.MuxerUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p {
    public static int a(ByteBuffer r3, int r4) {
        return r3.getShort(r4) & 65535;
    }

    private static int b(ByteBuffer r7) {
        a(r7);
        int r3 = r7.capacity();
        if (r3 >= 22) goto L5;
        return -1;
    L5:
        int r4 = r3 - 22;
        int r5 = Math.min(r4, 65535);
        int r6 = 0;
    L6:
        if (r6 > r5) goto L13;
        int r8 = r4 - r6;
        if (r7.getInt(r8) != 101010256) goto L12;
        if (a(r7, r8 + 20) != r6) goto L12;
        return r8;
    L12:
        r6 = r6 + 1;
        goto L6
    L13:
        return -1;
    }

    public static long c(ByteBuffer r3) {
        a(r3);
        return b(r3, r3.position() + 16);
    }

    public static long d(ByteBuffer r3) {
        a(r3);
        return b(r3, r3.position() + 12);
    }

    public static int e(ByteBuffer r3) {
        a(r3);
        return a(r3, r3.position() + 10);
    }

    public static o<ByteBuffer, Long> a(q r4) {
        if (r4.a() >= 22) goto L6;
        return null;
    L6:
        o<ByteBuffer, Long> r3 = a(r4, 0);
        if (r3 == null) goto L10;
        return r3;
    L10:
        return a(r4, 65535);
    }

    static long b(ByteBuffer r3, int r4) {
        return ((long) r3.getInt(r4)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    private static o<ByteBuffer, Long> a(q r8, int r9) {
        if (r9 < 0) goto L14;
        if (r9 > 65535) goto L14;
        long r3 = r8.a();
        if (r3 >= 22) goto L8;
        return null;
    L8:
        int r10 = ((int) Math.min(r9, r3 - 22)) + 22;
        long r4 = r3 - ((long) r10);
        ByteBuffer r11 = r8.a(r4, r10);
        ByteOrder r12 = ByteOrder.LITTLE_ENDIAN;
        r11.order(r12);
        int r5 = b(r11);
        if (r5 != (-1)) goto L11;
        return null;
    L11:
        r11.position(r5);
        ByteBuffer r13 = r11.slice();
        r13.order(r12);
        return o.a(r13, Long.valueOf(r4 + ((long) r5)));
    L14:
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(r9)));
    }

    static void a(ByteBuffer r3) {
        if (r3.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
