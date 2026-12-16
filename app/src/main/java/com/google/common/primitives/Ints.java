package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Ints extends IntsMethodsForWeb {

    @GwtCompatible
    private static class IntArrayAsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f37859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37861c;

        IntArrayAsList(int[] r3) {
            this(r3, 0, r3.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Integer) == true) goto L5;
            return false;
        L5:
            if (Ints.a(this.f37859a, ((Integer) r4).intValue(), this.f37860b, this.f37861c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Integer d(int r3) {
            Preconditions.r(r3, size());
            return Integer.valueOf(this.f37859a[this.f37860b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof IntArrayAsList) == false) goto L18;
            IntArrayAsList r9 = (IntArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37859a[this.f37860b + r4] != r9.f37859a[r9.f37860b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Integer f(int r4, Integer r5) {
            Preconditions.r(r4, size());
            int[] r3 = this.f37859a;
            int r6 = this.f37860b;
            int r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Integer) Preconditions.t(r5)).intValue();
            return Integer.valueOf(r7);
        }

        int[] g() {
            return Arrays.copyOfRange(this.f37859a, this.f37860b, this.f37861c);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37860b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37861c) goto L6;
            r4 = (r4 * 31) + Ints.j(this.f37859a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Integer) == false) goto L8;
            int r5 = Ints.a(this.f37859a, ((Integer) r4).intValue(), this.f37860b, this.f37861c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37860b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Integer) == false) goto L8;
            int r5 = Ints.b(this.f37859a, ((Integer) r4).intValue(), this.f37860b, this.f37861c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37860b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Integer) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37861c - this.f37860b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            int[] r3 = this.f37859a;
            int r6 = this.f37860b;
            return new IntArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 5);
            r3.append('[');
            r3.append(this.f37859a[this.f37860b]);
            int r4 = this.f37860b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37861c) goto L6;
            r3.append(", ");
            r3.append(this.f37859a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }

        IntArrayAsList(int[] r3, int r4, int r5) {
            this.f37859a = r3;
            this.f37860b = r4;
            this.f37861c = r5;
        }
    }

    private static final class IntConverter extends Converter<String, Integer> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final IntConverter f37862b = null;
        private static final long serialVersionUID = 1;

        static {
            f37862b = new IntConverter();
        }

        private IntConverter() {
        }

        private Object readResolve() {
            return f37862b;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Integer) r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        protected String i(Integer r3) {
            return r3.toString();
        }

        protected Integer j(String r3) {
            return Integer.decode(r3);
        }

        public String toString() {
            return "Ints.stringConverter()";
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<int[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37863a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37864b = null;

        static {
            f37863a = new LexicographicalComparator("INSTANCE", 0);
            f37864b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37863a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37864b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(int[] r3, int[] r4) {
            return f(r3, r4);
        }

        public int f(int[] r5, int[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = Ints.e(r5[r4], r6[r4]);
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
            return "Ints.lexicographicalComparator()";
        }
    }

    static /* synthetic */ int a(int[] r3, int r4, int r5, int r6) {
        return l(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(int[] r3, int r4, int r5, int r6) {
        return m(r3, r4, r5, r6);
    }

    public static List c(int... r3) {
        if (r3.length != 0) goto L7;
        return Collections.EMPTY_LIST;
    L7:
        return new IntArrayAsList(r3);
    }

    public static int d(long r3) {
        int r4 = (int) r3;
        if (r4 != r3) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.i(r5, "Out of range: %s", r3);
        return r4;
    L5:
        r5 = false;
        goto L6
    }

    public static int e(int r3, int r4) {
        if (r3 >= r4) goto L5;
        return -1;
    L5:
        if (r3 <= r4) goto L8;
        return 1;
    L8:
        return 0;
    }

    public static int[] f(int[]... r7) {
        int r3 = r7.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + r7[r4].length;
        r4 = r4 + 1;
        goto L3
    L5:
        int[] r6 = new int[r5];
        int r8 = r7.length;
        int r9 = 0;
        int r10 = 0;
    L6:
        if (r9 >= r8) goto L8;
        int[] r11 = r7[r9];
        System.arraycopy(r11, 0, r6, r10, r11.length);
        r10 = r10 + r11.length;
        r9 = r9 + 1;
        goto L6
    L8:
        return r6;
    }

    public static int g(int r3, int r4, int r5) {
        if (r4 > r5) goto L4;
        boolean r6 = true;
    L5:
        Preconditions.h(r6, "min (%s) must be less than or equal to max (%s)", r4, r5);
        return Math.min(Math.max(r3, r4), r5);
    L4:
        r6 = false;
        goto L5
    }

    public static int h(byte[] r6) {
        if (r6.length < 4) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.h(r3, "array too small: %s < %s", r6.length, 4);
        return i(r6[0], r6[1], r6[2], r6[3]);
    L5:
        r3 = false;
        goto L6
    }

    public static int i(byte r3, byte r4, byte r5, byte r6) {
        return (((r3 << 24) | ((r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public static int j(int r3) {
        return r3;
    }

    public static int k(int[] r3, int r4) {
        return l(r3, r4, 0, r3.length);
    }

    private static int l(int[] r3, int r4, int r5, int r6) {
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

    private static int m(int[] r3, int r4, int r5, int r6) {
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

    public static int n(int... r3) {
        int r4 = 1;
        if (r3.length <= 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.d(r5);
        int r6 = r3[0];
    L8:
        if (r4 >= r3.length) goto L13;
        int r7 = r3[r4];
        if (r7 >= r6) goto L12;
        r6 = r7;
    L12:
        r4 = r4 + 1;
        goto L8
    L13:
        return r6;
    L5:
        r5 = false;
        goto L6
    }

    public static int o(long r3) {
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r3 >= (-2147483648L)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) r3;
    }

    public static int[] p(Collection r4) {
        if ((r4 instanceof IntArrayAsList) == true) goto L5;
        Object[] r5 = r4.toArray();
        int r3 = r5.length;
        int[] r6 = new int[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L9;
        r6[r7] = ((Number) Preconditions.t(r5[r7])).intValue();
        r7 = r7 + 1;
        goto L7
    L9:
        return r6;
    L5:
        return ((IntArrayAsList) r4).g();
    }

    public static byte[] q(int r5) {
        return new byte[]{(byte) (r5 >> 24), (byte) (r5 >> 16), (byte) (r5 >> 8), (byte) r5};
    }

    public static Integer r(String r3) {
        return s(r3, 10);
    }

    public static Integer s(String r4, int r5) {
        Long r6 = Longs.m(r4, r5);
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.longValue() == r6.intValue()) goto L8;
        return null;
    L8:
        return Integer.valueOf(r6.intValue());
    }
}
