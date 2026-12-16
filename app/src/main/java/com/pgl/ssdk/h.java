package com.pgl.ssdk;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f58735a = null;

    static {
        f58735a = "0123456789abcdef".toCharArray();
    }

    public static i a(q r9, t r10, int r11) {
        d.a r12 = d.a(r9, r10);     // Catch: b -> L5
        long r3 = r12.b();     // Catch: b -> L5
        q r13 = r12.a();     // Catch: b -> L5
        ByteBuffer r14 = r13.a(0, (int) r13.a());
        r14.order(ByteOrder.LITTLE_ENDIAN);
        return new i(a(r14, r11), r3, r10.a(), r10.e(), r10.d());
    L5:
        e = move-exception;
        throw new j(e.getMessage(), e);
    }

    public static ByteBuffer b(ByteBuffer r4) {
        if (r4.remaining() < 4) goto L15;
        int r3 = r4.getInt();
        if (r3 < 0) goto L13;
        if (r3 > r4.remaining()) goto L11;
        return b(r4, r3);
    L11:
        throw new a("Length-prefixed field longer than remaining buffer. Field length: " + r3 + ", remaining: " + r4.remaining());
    L13:
        throw new IllegalArgumentException("Negative length");
    L15:
        throw new a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + r4.remaining());
    }

    public static byte[] c(ByteBuffer r4) {
        int r3 = r4.getInt();
        if (r3 < 0) goto L11;
        if (r3 > r4.remaining()) goto L9;
        byte[] r5 = new byte[r3];
        r4.get(r5);
        return r5;
    L9:
        throw new a("Underflow while reading length-prefixed value. Length: " + r3 + ", available: " + r4.remaining());
    L11:
        throw new a("Negative length");
    }

    public static ByteBuffer a(ByteBuffer r9, int r10) {
        a(r9);
        ByteBuffer r11 = a(r9, 8, r9.capacity() - 24);
        int r3 = 0;
    L4:
        if (r11.hasRemaining() == false) goto L25;
        r3 = r3 + 1;
        if (r11.remaining() < 8) goto L23;
        long r4 = r11.getLong();
        if (r4 < 4) goto L21;
        if (r4 > 2147483647L) goto L21;
        int r5 = (int) r4;
        int r6 = r11.position() + r5;
        if (r5 > r11.remaining()) goto L19;
        if (r11.getInt() == r10) goto L16;
        r11.position(r6);
        goto L4
    L16:
        return b(r11, r5 - 4);
    L19:
        throw new j("APK Signing Block entry #" + r3 + " size out of range: " + r5 + ", available: " + r11.remaining());
    L21:
        throw new j("APK Signing Block entry #" + r3 + " size out of range: " + r4);
    L23:
        throw new j("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(r3)));
    L25:
        throw new j("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(r10)));
    }

    private static ByteBuffer b(ByteBuffer r3, int r4) {
        if (r4 < 0) goto L16;
        int r5 = r3.limit();
        int r6 = r3.position();
        int r7 = r4 + r6;
        if (r7 < r6) goto L14;
        if (r7 > r5) goto L14;
        r3.limit(r7);
        ByteBuffer r8 = r3.slice();     // Catch: Throwable -> L10
        r8.order(r3.order());     // Catch: Throwable -> L10
        r3.position(r7);     // Catch: Throwable -> L10
        r3.limit(r5);
        return r8;
    L10:
        th = move-exception;
        r3.limit(r5);
        throw th;
    L14:
        throw new BufferUnderflowException();
    L16:
        throw new IllegalArgumentException("size: ".concat(String.valueOf(r4)));
    }

    private static ByteBuffer a(ByteBuffer r3, int r4, int r5) {
        if (r4 < 0) goto L18;
        if (r5 < r4) goto L16;
        int r6 = r3.capacity();
        if (r5 > r3.capacity()) goto L14;
        int r7 = r3.limit();
        int r8 = r3.position();
        r3.position(0);     // Catch: Throwable -> L10
        r3.limit(r5);     // Catch: Throwable -> L10
        r3.position(r4);     // Catch: Throwable -> L10
        ByteBuffer r9 = r3.slice();     // Catch: Throwable -> L10
        r9.order(r3.order());     // Catch: Throwable -> L10
        r3.position(0);
        r3.limit(r7);
        r3.position(r8);
        return r9;
    L10:
        th = move-exception;
        r3.position(0);
        r3.limit(r7);
        r3.position(r8);
        throw th;
    L14:
        throw new IllegalArgumentException("end > capacity: " + r5 + " > " + r6);
    L16:
        throw new IllegalArgumentException("end < start: " + r5 + " < " + r4);
    L18:
        throw new IllegalArgumentException("start: ".concat(String.valueOf(r4)));
    }

    public static void a(ByteBuffer r3) {
        if (r3.order() != ByteOrder.LITTLE_ENDIAN) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
