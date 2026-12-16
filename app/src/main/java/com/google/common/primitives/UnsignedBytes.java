package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.Comparator;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class UnsignedBytes {

    @VisibleForTesting
    static class LexicographicalComparatorHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String f37882a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Comparator f37883b = null;

        static final enum PureJavaComparator extends Enum<PureJavaComparator> implements Comparator<byte[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final PureJavaComparator f37884a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final /* synthetic */ PureJavaComparator[] f37885b = null;

            static {
                f37884a = new PureJavaComparator("INSTANCE", 0);
                f37885b = d();
            }

            private PureJavaComparator(String r3, int r4) {
                super(r3, r4);
            }

            private static /* synthetic */ PureJavaComparator[] d() {
                return new PureJavaComparator[]{f37884a};
            }

            public static PureJavaComparator valueOf(String r3) {
                return (PureJavaComparator) Enum.valueOf(PureJavaComparator.class, r3);
            }

            public static PureJavaComparator[] values() {
                return (PureJavaComparator[]) f37885b.clone();
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(byte[] r3, byte[] r4) {
                return f(r3, r4);
            }

            public int f(byte[] r5, byte[] r6) {
                int r3 = Math.min(r5.length, r6.length);
                int r4 = 0;
            L3:
                if (r4 >= r3) goto L9;
                int r7 = UnsignedBytes.b(r5[r4], r6[r4]);
                if (r7 != 0) goto L6;
                r4 = r4 + 1;
                goto L3
            L6:
                return r7;
            L9:
                return r5.length - r6.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }
        }

        @VisibleForTesting
        static final enum UnsafeComparator extends Enum<UnsafeComparator> implements Comparator<byte[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final UnsafeComparator f37886a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            static final boolean f37887b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            static final Unsafe f37888c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            static final int f37889d = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static final /* synthetic */ UnsafeComparator[] f37890e = null;

            static {
                f37886a = new UnsafeComparator("INSTANCE", 0);
                f37890e = d();
                f37887b = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
                Unsafe r3 = h();
                f37888c = r3;
                int r4 = r3.arrayBaseOffset(byte[].class);
                f37889d = r4;
                if ("64".equals(System.getProperty("sun.arch.data.model")) == false) goto L10;
                if ((r4 % 8) != 0) goto L10;
                if (r3.arrayIndexScale(byte[].class) != 1) goto L10;
                return;
            L10:
                throw new Error();
            }

            private UnsafeComparator(String r3, int r4) {
                super(r3, r4);
            }

            private static /* synthetic */ UnsafeComparator[] d() {
                return new UnsafeComparator[]{f37886a};
            }

            private static Unsafe h() {
                return Unsafe.getUnsafe();
            L4:
                return (Unsafe) AccessController.doPrivileged(new AnonymousClass1());
            L6:
                e = move-exception;
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }

            public static UnsafeComparator valueOf(String r3) {
                return (UnsafeComparator) Enum.valueOf(UnsafeComparator.class, r3);
            }

            public static UnsafeComparator[] values() {
                return (UnsafeComparator[]) f37890e.clone();
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(byte[] r3, byte[] r4) {
                return f(r3, r4);
            }

            public int f(byte[] r12, byte[] r13) {
                int r3 = Math.min(r12.length, r13.length);
                int r4 = r3 & (-8);
                int r5 = 0;
            L3:
                if (r5 >= r4) goto L13;
                Unsafe r6 = f37888c;
                int r7 = f37889d;
                long r8 = r5;
                long r9 = r6.getLong(r12, ((long) r7) + r8);
                long r10 = r6.getLong(r13, ((long) r7) + r8);
                if (r9 != r10) goto L7;
                r5 = r5 + 8;
                goto L3
            L7:
                if (f37887b == true) goto L9;
                int r14 = Long.numberOfTrailingZeros(r9 ^ r10) & (-8);
                return ((int) ((r9 >>> r14) & 255)) - ((int) ((r10 >>> r14) & 255));
            L9:
                return UnsignedLongs.a(r9, r10);
            L13:
                if (r5 >= r3) goto L19;
                int r11 = UnsignedBytes.b(r12[r5], r13[r5]);
                if (r11 != 0) goto L16;
                r5 = r5 + 1;
                goto L13
            L16:
                return r11;
            L19:
                return r12.length - r13.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }
        }

        static {
            f37882a = LexicographicalComparatorHolder.class.getName() + "$UnsafeComparator";
            f37883b = a();
        }

        static Comparator a() {
            Object[] r3 = Class.forName(f37882a).getEnumConstants();     // Catch: Throwable -> L4
            Objects.requireNonNull(r3);     // Catch: Throwable -> L4
            return (Comparator) r3[0];
        L5:
            return UnsignedBytes.c();
        }
    }

    public static byte a(long r4) {
        if ((r4 >> 8) != 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.i(r3, "out of range: %s", r4);
        return (byte) r4;
    L5:
        r3 = false;
        goto L6
    }

    public static int b(byte r3, byte r4) {
        return d(r3) - d(r4);
    }

    static Comparator c() {
        return LexicographicalComparatorHolder.PureJavaComparator.f37884a;
    }

    public static int d(byte r3) {
        return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
