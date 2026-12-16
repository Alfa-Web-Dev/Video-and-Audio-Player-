package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class ByteBufferWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f40049a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f40050b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f40051c = 0;

    static {
        f40049a = new ThreadLocal();
        Class r3 = b("java.io.FileOutputStream");
        f40050b = r3;
        f40051c = a(r3);
    }

    private static long a(Class r3) {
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

    private static Class b(String r3) {
        return Class.forName(r3);
    L4:
        return null;
    }
}
