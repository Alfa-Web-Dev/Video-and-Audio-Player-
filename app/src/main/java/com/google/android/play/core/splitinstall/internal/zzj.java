package com.google.android.play.core.splitinstall.internal;

import android.util.Pair;
import androidx.media3.muxer.MuxerUtil;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class zzj {
    public static long a(ByteBuffer r3) {
        g(r3);
        return e(r3, r3.position() + 16);
    }

    public static long b(ByteBuffer r3) {
        g(r3);
        return e(r3, r3.position() + 12);
    }

    static Pair c(RandomAccessFile r4) {
        if (r4.length() >= 22) goto L6;
        return null;
    L6:
        Pair r3 = f(r4, 0);
        if (r3 == null) goto L10;
        return r3;
    L10:
        return f(r4, 65535);
    }

    public static void d(ByteBuffer r3, long r4) {
        g(r3);
        int r5 = r3.position() + 16;
        if (r4 < 0) goto L9;
        if (r4 > MuxerUtil.UNSIGNED_INT_MAX_VALUE) goto L9;
        r3.putInt(r3.position() + r5, (int) r4);
        return;
    L9:
        throw new IllegalArgumentException("uint32 value of out range: " + r4);
    }

    private static long e(ByteBuffer r3, int r4) {
        return ((long) r3.getInt(r4)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    private static Pair f(RandomAccessFile r9, int r10) {
        long r3 = r9.length();
        if (r3 >= 22) goto L5;
        return null;
    L5:
        ByteBuffer r11 = ByteBuffer.allocate(((int) Math.min(r10, (-22) + r3)) + 22);
        r11.order(ByteOrder.LITTLE_ENDIAN);
        long r4 = r3 - ((long) r11.capacity());
        r9.seek(r4);
        r9.readFully(r11.array(), r11.arrayOffset(), r11.capacity());
        g(r11);
        int r12 = r11.capacity();
        if (r12 >= 22) goto L8;
    L7:
        int r6 = -1;
    L16:
        if (r6 != (-1)) goto L18;
        return null;
    L18:
        r11.position(r6);
        ByteBuffer r13 = r11.slice();
        r13.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(r13, Long.valueOf(r4 + ((long) r6)));
    L8:
        int r14 = r12 - 22;
        int r5 = Math.min(r14, 65535);
        int r7 = 0;
    L9:
        if (r7 >= r5) goto L7;
        r6 = r14 - r7;
        if (r11.getInt(r6) != 101010256) goto L15;
        if (((char) r11.getShort(r6 + 20)) == r7) goto L16;
    L15:
        r7 = r7 + 1;
        goto L9
    }

    private static void g(ByteBuffer r3) {
        if (r3.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
