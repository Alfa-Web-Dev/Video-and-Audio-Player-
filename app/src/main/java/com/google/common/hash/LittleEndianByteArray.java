package com.google.common.hash;

import com.inmobi.media.core.config.models.AdConfig;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class LittleEndianByteArray {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LittleEndianBytes f37473a = null;

    /* JADX INFO: renamed from: com.google.common.hash.LittleEndianByteArray$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract enum JavaLittleEndianBytes extends Enum<JavaLittleEndianBytes> implements LittleEndianBytes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final JavaLittleEndianBytes f37474a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ JavaLittleEndianBytes[] f37475b = null;

        static {
            final String r3 = "INSTANCE";
            final int r4 = 0;
            f37474a = new AnonymousClass1(r3, r4);
            f37475b = d();
        }

        private JavaLittleEndianBytes(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ JavaLittleEndianBytes[] d() {
            return new JavaLittleEndianBytes[]{f37474a};
        }

        public static JavaLittleEndianBytes valueOf(String r3) {
            return (JavaLittleEndianBytes) Enum.valueOf(JavaLittleEndianBytes.class, r3);
        }

        public static JavaLittleEndianBytes[] values() {
            return (JavaLittleEndianBytes[]) f37475b.clone();
        }

        /* synthetic */ JavaLittleEndianBytes(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    private interface LittleEndianBytes {
        long a(byte[] r3, int r4);
    }

    private static abstract enum UnsafeByteArray extends Enum<UnsafeByteArray> implements LittleEndianBytes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UnsafeByteArray f37476a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final UnsafeByteArray f37477b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Unsafe f37478c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37479d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ UnsafeByteArray[] f37480e = null;

        static {
            final String r3 = "UNSAFE_LITTLE_ENDIAN";
            final int r4 = 0;
            f37476a = new AnonymousClass1(r3, r4);
            final String r5 = "UNSAFE_BIG_ENDIAN";
            final int r6 = 1;
            f37477b = new AnonymousClass2(r5, r6);
            f37480e = h();
            Unsafe r7 = o();
            f37478c = r7;
            f37479d = r7.arrayBaseOffset(byte[].class);
            if (r7.arrayIndexScale(byte[].class) != 1) goto L6;
            return;
        L6:
            throw new AssertionError();
        }

        private UnsafeByteArray(String r3, int r4) {
            super(r3, r4);
        }

        public static /* synthetic */ Unsafe d() {
            return p();
        }

        private static /* synthetic */ UnsafeByteArray[] h() {
            return new UnsafeByteArray[]{f37476a, f37477b};
        }

        static /* synthetic */ int i() {
            return f37479d;
        }

        static /* synthetic */ Unsafe k() {
            return f37478c;
        }

        private static Unsafe o() {
            return Unsafe.getUnsafe();
        L4:
            return (Unsafe) AccessController.doPrivileged(new a());
        L6:
            e = move-exception;
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }

        private static /* synthetic */ Unsafe p() {
            Field[] r3 = Unsafe.class.getDeclaredFields();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L10;
            Field r6 = r3[r5];
            r6.setAccessible(true);
            Object r7 = r6.get(null);
            if (Unsafe.class.isInstance(r7) == true) goto L7;
            r5 = r5 + 1;
            goto L3
        L7:
            return (Unsafe) Unsafe.class.cast(r7);
        L10:
            throw new NoSuchFieldError("the Unsafe");
        }

        public static UnsafeByteArray valueOf(String r3) {
            return (UnsafeByteArray) Enum.valueOf(UnsafeByteArray.class, r3);
        }

        public static UnsafeByteArray[] values() {
            return (UnsafeByteArray[]) f37480e.clone();
        }

        /* synthetic */ UnsafeByteArray(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    static {
        LittleEndianBytes r3 = JavaLittleEndianBytes.f37474a;
        if ("amd64".equals(System.getProperty("os.arch")) == true) goto L6;
    L12:
        goto L9
    L6:
        if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) == false) goto L8;
        r3 = UnsafeByteArray.f37476a;     // Catch: Throwable -> L11
        goto L12
    L8:
        r3 = UnsafeByteArray.f37477b;     // Catch: Throwable -> L11
    L9:
        f37473a = r3;
    }

    static int a(byte[] r3, int r4) {
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    }

    static long b(byte[] r3, int r4) {
        return f37473a.a(r3, r4);
    }

    static long c(byte[] r7, int r8, int r9) {
        int r10 = Math.min(r9, 8);
        long r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r10) goto L5;
        r3 = r3 | ((((long) r7[r8 + r4]) & 255) << (r4 * 8));
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }
}
