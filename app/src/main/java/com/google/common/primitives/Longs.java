package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Longs {

    static final class AsciiDigits {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f37865a = null;

        static {
            byte[] r3 = new byte[128];
            Arrays.fill(r3, (byte) -1);
            int r4 = 0;
            int r5 = 0;
        L4:
            if (r5 >= 10) goto L7;
            r3[r5 + 48] = (byte) r5;
            r5 = r5 + 1;
        L7:
            if (r4 >= 26) goto L9;
            byte r6 = (byte) (r4 + 10);
            r3[r4 + 65] = r6;
            r3[r4 + 97] = r6;
            r4 = r4 + 1;
            goto L7
        L9:
            f37865a = r3;
        }

        static int a(char r3) {
            if (r3 < 128) goto L5;
            return -1;
        L5:
            return f37865a[r3];
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<long[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37866a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37867b = null;

        static {
            f37866a = new LexicographicalComparator("INSTANCE", 0);
            f37867b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37866a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37867b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(long[] r3, long[] r4) {
            return f(r3, r4);
        }

        public int f(long[] r7, long[] r8) {
            int r3 = Math.min(r7.length, r8.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r5 = Longs.d(r7[r4], r8[r4]);
            if (r5 != 0) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r5;
        L9:
            return r7.length - r8.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }
    }

    @GwtCompatible
    private static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f37868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37870c;

        LongArrayAsList(long[] r3, int r4, int r5) {
            this.f37868a = r3;
            this.f37869b = r4;
            this.f37870c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r5) {
            if ((r5 instanceof Long) == true) goto L5;
            return false;
        L5:
            if (Longs.a(this.f37868a, ((Long) r5).longValue(), this.f37869b, this.f37870c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Long d(int r4) {
            Preconditions.r(r4, size());
            return Long.valueOf(this.f37868a[this.f37869b + r4]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r10) {
            if (r10 != this) goto L6;
            return true;
        L6:
            if ((r10 instanceof LongArrayAsList) == false) goto L18;
            LongArrayAsList r11 = (LongArrayAsList) r10;
            int r3 = size();
            if (r11.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37868a[this.f37869b + r4] != r11.f37868a[r11.f37869b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r10);
        }

        public Long f(int r5, Long r6) {
            Preconditions.r(r5, size());
            long[] r3 = this.f37868a;
            int r4 = this.f37869b;
            long r7 = r3[r4 + r5];
            r3[r4 + r5] = ((Long) Preconditions.t(r6)).longValue();
            return Long.valueOf(r7);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37869b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37870c) goto L6;
            r4 = (r4 * 31) + Longs.g(this.f37868a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r5) {
            if ((r5 instanceof Long) == false) goto L8;
            int r6 = Longs.a(this.f37868a, ((Long) r5).longValue(), this.f37869b, this.f37870c);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.f37869b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r5) {
            if ((r5 instanceof Long) == false) goto L8;
            int r6 = Longs.b(this.f37868a, ((Long) r5).longValue(), this.f37869b, this.f37870c);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.f37869b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Long) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37870c - this.f37869b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            long[] r3 = this.f37868a;
            int r6 = this.f37869b;
            return new LongArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 10);
            r3.append('[');
            r3.append(this.f37868a[this.f37869b]);
            int r4 = this.f37869b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37870c) goto L6;
            r3.append(", ");
            r3.append(this.f37868a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    private static final class LongConverter extends Converter<String, Long> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final LongConverter f37871b = null;
        private static final long serialVersionUID = 1;

        static {
            f37871b = new LongConverter();
        }

        private LongConverter() {
        }

        private Object readResolve() {
            return f37871b;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Long) r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        protected String i(Long r3) {
            return r3.toString();
        }

        protected Long j(String r3) {
            return Long.decode(r3);
        }

        public String toString() {
            return "Longs.stringConverter()";
        }
    }

    static /* synthetic */ int a(long[] r3, long r4, int r5, int r6) {
        return h(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(long[] r3, long r4, int r5, int r6) {
        return i(r3, r4, r5, r6);
    }

    private static int c(long r3) {
        int r4 = (int) r3;
        if (r3 != r4) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.i(r5, "the total number of elements (%s) in the arrays must fit in an int", r3);
        return r4;
    L5:
        r5 = false;
        goto L6
    }

    public static int d(long r3, long r4) {
        if (r3 >= r4) goto L6;
        return -1;
    L6:
        if (r3 <= r4) goto L9;
        return 1;
    L9:
        return 0;
    }

    public static long[] e(long[]... r7) {
        int r3 = r7.length;
        long r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4 = r4 + ((long) r7[r5].length);
        r5 = r5 + 1;
        goto L3
    L5:
        long[] r6 = new long[c(r4)];
        int r8 = r7.length;
        int r9 = 0;
        int r10 = 0;
    L6:
        if (r9 >= r8) goto L8;
        long[] r11 = r7[r9];
        System.arraycopy(r11, 0, r6, r10, r11.length);
        r10 = r10 + r11.length;
        r9 = r9 + 1;
        goto L6
    L8:
        return r6;
    }

    public static long f(byte r5, byte r6, byte r7, byte r8, byte r9, byte r10, byte r11, byte r12) {
        long r3 = (((long) r5) & 255) << 56;
        return ((((((((((long) r6) & 255) << 48) | r3) | ((((long) r7) & 255) << 40)) | ((((long) r8) & 255) << 32)) | ((((long) r9) & 255) << 24)) | ((((long) r10) & 255) << 16)) | ((((long) r11) & 255) << 8)) | (((long) r12) & 255);
    }

    public static int g(long r3) {
        return (int) (r3 ^ (r3 >>> 32));
    }

    private static int h(long[] r3, long r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L7;
        if (r3[r5] == r4) goto L5;
        r5 = r5 + 1;
        goto L2
    L5:
        return r5;
    L7:
        return -1;
    }

    private static int i(long[] r3, long r4, int r5, int r6) {
        int r7 = r6 - 1;
    L3:
        if (r7 < r5) goto L8;
        if (r3[r7] == r4) goto L6;
        r7 = r7 - 1;
        goto L3
    L6:
        return r7;
    L8:
        return -1;
    }

    public static long j(long... r6) {
        int r3 = 1;
        if (r6.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        long r5 = r6[0];
    L8:
        if (r3 >= r6.length) goto L13;
        long r7 = r6[r3];
        if (r7 <= r5) goto L12;
        r5 = r7;
    L12:
        r3 = r3 + 1;
        goto L8
    L13:
        return r5;
    L5:
        r4 = false;
        goto L6
    }

    public static long k(long... r6) {
        int r3 = 1;
        if (r6.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        long r5 = r6[0];
    L8:
        if (r3 >= r6.length) goto L13;
        long r7 = r6[r3];
        if (r7 >= r5) goto L12;
        r5 = r7;
    L12:
        r3 = r3 + 1;
        goto L8
    L13:
        return r5;
    L5:
        r4 = false;
        goto L6
    }

    public static byte[] l(long r5) {
        byte[] r3 = new byte[8];
        int r4 = 7;
    L3:
        if (r4 < 0) goto L5;
        r3[r4] = (byte) (255 & r5);
        r5 = r5 >> 8;
        r4 = r4 - 1;
        goto L3
    L5:
        return r3;
    }

    public static Long m(String r18, int r19) {
        if (((String) Preconditions.t(r18)).isEmpty() == false) goto L6;
        return null;
    L6:
        if (r19 < 2) goto L43;
        if (r19 > 36) goto L43;
        int r3 = 0;
        if (r18.charAt(0) != '-') goto L13;
        r3 = 1;
    L13:
        if (r3 != r18.length()) goto L15;
        return null;
    L15:
        int r4 = r3 + 1;
        int r5 = AsciiDigits.a(r18.charAt(r3));
        if (r5 < 0) goto L41;
        if (r5 >= r19) goto L41;
        long r6 = -r5;
        long r7 = r19;
        long r11 = Long.MIN_VALUE / r7;
    L21:
        if (r4 >= r18.length()) goto L33;
        int r13 = r4 + 1;
        int r8 = AsciiDigits.a(r18.charAt(r4));
        if (r8 < 0) goto L32;
        if (r8 >= r19) goto L32;
        if (r6 < r11) goto L32;
        long r9 = r6 * r7;
        long r14 = r8;
        if (r9 < (r14 - Long.MIN_VALUE)) goto L30;
        r6 = r9 - r14;
        r4 = r13;
        goto L21
    L30:
        return null;
    L32:
        return null;
    L33:
        if (r3 == 0) goto L37;
        return Long.valueOf(r6);
    L37:
        if (r6 != Long.MIN_VALUE) goto L40;
        return null;
    L40:
        return Long.valueOf(-r6);
    L41:
        return null;
    L43:
        throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + r19);
    }
}
