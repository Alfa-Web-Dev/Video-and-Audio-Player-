package com.google.protobuf;

import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes5.dex */
final class ByteBufferWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f45132a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f45133b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f45134c = 0;

    static {
        f45132a = new ThreadLocal();
        Class r3 = e("java.io.FileOutputStream");
        f45133b = r3;
        f45134c = b(r3);
    }

    private static byte[] a() {
        SoftReference r3 = (SoftReference) f45132a.get();
        if (r3 != null) goto L7;
        return null;
    L7:
        return (byte[]) r3.get();
    }

    private static long b(Class r3) {
        if (r3 != null) goto L10;
        return -1;
    L10:
        if (UnsafeUtil.J() == false) goto L12;
        return UnsafeUtil.M(r3.getDeclaredField("channel"));
    L12:
        return -1;
    L13:
        return -1;
    }

    private static byte[] c(int r3) {
        int r4 = Math.max(r3, 1024);
        byte[] r5 = a();
        if (r5 != null) goto L5;
    L8:
        byte[] r6 = new byte[r4];
        if (r4 > 16384) goto L11;
        f(r6);
    L11:
        return r6;
    L5:
        if (d(r4, r5.length) == true) goto L8;
        return r5;
    }

    private static boolean d(int r3, int r4) {
        if (r4 < r3) goto L4;
        return false;
    L4:
        if (r4 >= (r3 * 0.5f)) goto L9;
        return true;
    L9:
        return false;
    }

    private static Class e(String r3) {
        return Class.forName(r3);
    L4:
        return null;
    }

    private static void f(byte[] r3) {
        f45132a.set(new SoftReference(r3));
    }

    static void g(ByteBuffer r4, OutputStream r5) {
        int r3 = r4.position();
    L6:
        th = move-exception;
        Java8Compatibility.d(r4, r3);
        throw th;
    L4:
        if (r4.hasArray() == false) goto L9;
        r5.write(r4.array(), r4.arrayOffset() + r4.position(), r4.remaining());     // Catch: Throwable -> L6
    L15:
        Java8Compatibility.d(r4, r3);
        return;
    L9:
        if (h(r4, r5) == true) goto L15;
        byte[] r6 = c(r4.remaining());     // Catch: Throwable -> L6
    L12:
        if (r4.hasRemaining() == false) goto L15;
        int r7 = Math.min(r4.remaining(), r6.length);     // Catch: Throwable -> L6
        r4.get(r6, 0, r7);     // Catch: Throwable -> L6
        r5.write(r6, 0, r7);     // Catch: Throwable -> L6
        goto L12
    }

    private static boolean h(ByteBuffer r4, OutputStream r5) {
        long r3 = f45134c;
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (f45133b.isInstance(r5) == false) goto L16;
        WritableByteChannel r6 = (WritableByteChannel) UnsafeUtil.H(r5, r3);     // Catch: ClassCastException -> L8
    L9:
        if (r6 == null) goto L17;
        r6.write(r4);
        return true;
    L17:
        return false;
    L8:
        r6 = null;
        goto L9
    L16:
        return false;
    }
}
