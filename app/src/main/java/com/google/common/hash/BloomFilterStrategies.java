package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract enum BloomFilterStrategies extends Enum<BloomFilterStrategies> implements BloomFilter.Strategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BloomFilterStrategies f37424a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BloomFilterStrategies f37425b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ BloomFilterStrategies[] f37426c = null;

    static final class LockFreeBitArray {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicLongArray f37427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LongAddable f37428b;

        LockFreeBitArray(long[] r7) {
            int r3 = 0;
            if (r7.length <= 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.e(r4, "data length is zero!");
            this.f37427a = new AtomicLongArray(r7);
            this.f37428b = LongAddables.a();
            int r5 = r7.length;
            long r6 = 0;
        L7:
            if (r3 >= r5) goto L9;
            r6 = r6 + ((long) Long.bitCount(r7[r3]));
            r3 = r3 + 1;
            goto L7
        L9:
            this.f37428b.add(r6);
            return;
        L5:
            r4 = false;
            goto L6
        }

        public static long[] c(AtomicLongArray r5) {
            int r3 = r5.length();
            long[] r4 = new long[r3];
            int r6 = 0;
        L3:
            if (r6 >= r3) goto L5;
            r4[r6] = r5.get(r6);
            r6 = r6 + 1;
            goto L3
        L5:
            return r4;
        }

        long a() {
            return ((long) this.f37427a.length()) * 64;
        }

        boolean b(long r5) {
            long r3 = this.f37427a.get((int) (r5 >>> 6));
            if (((1 << ((int) r5)) & r3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof LockFreeBitArray) == true) goto L5;
            return false;
        L5:
            return Arrays.equals(c(this.f37427a), c(((LockFreeBitArray) r3).f37427a));
        }

        public int hashCode() {
            return Arrays.hashCode(c(this.f37427a));
        }
    }

    static {
        final String r3 = "MURMUR128_MITZ_32";
        final int r4 = 0;
        f37424a = new AnonymousClass1(r3, r4);
        final String r5 = "MURMUR128_MITZ_64";
        final int r6 = 1;
        f37425b = new AnonymousClass2(r5, r6);
        f37426c = d();
    }

    private BloomFilterStrategies(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ BloomFilterStrategies[] d() {
        return new BloomFilterStrategies[]{f37424a, f37425b};
    }

    public static BloomFilterStrategies valueOf(String r3) {
        return (BloomFilterStrategies) Enum.valueOf(BloomFilterStrategies.class, r3);
    }

    public static BloomFilterStrategies[] values() {
        return (BloomFilterStrategies[]) f37426c.clone();
    }

    /* synthetic */ BloomFilterStrategies(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
