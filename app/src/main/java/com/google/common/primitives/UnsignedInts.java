package com.google.common.primitives;

import androidx.media3.muxer.MuxerUtil;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedInts {

    static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<int[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37895a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37896b = null;

        static {
            f37895a = new LexicographicalComparator("INSTANCE", 0);
            f37896b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37895a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37896b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(int[] r3, int[] r4) {
            return f(r3, r4);
        }

        public int f(int[] r5, int[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L10;
            int r7 = r5[r4];
            int r8 = r6[r4];
            if (r7 != r8) goto L7;
            r4 = r4 + 1;
            goto L3
        L7:
            return UnsignedInts.b(r7, r8);
        L10:
            return r5.length - r6.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }
    }

    public static int a(long r4) {
        if ((r4 >> 32) != 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.i(r3, "out of range: %s", r4);
        return (int) r4;
    L5:
        r3 = false;
        goto L6
    }

    public static int b(int r3, int r4) {
        return Ints.e(c(r3), c(r4));
    }

    static int c(int r3) {
        return r3 ^ Integer.MIN_VALUE;
    }

    public static long d(int r4) {
        return ((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    public static String e(int r4, int r5) {
        return Long.toString(((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE, r5);
    }
}
