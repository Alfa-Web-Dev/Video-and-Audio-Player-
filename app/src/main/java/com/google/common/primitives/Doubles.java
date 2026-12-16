package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Doubles extends DoublesMethodsForWeb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Pattern f37829a = null;

    @GwtCompatible
    private static class DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double[] f37830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37832c;

        DoubleArrayAsList(double[] r3, int r4, int r5) {
            this.f37830a = r3;
            this.f37831b = r4;
            this.f37832c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r5) {
            if ((r5 instanceof Double) == true) goto L5;
            return false;
        L5:
            if (Doubles.a(this.f37830a, ((Double) r5).doubleValue(), this.f37831b, this.f37832c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Double d(int r4) {
            Preconditions.r(r4, size());
            return Double.valueOf(this.f37830a[this.f37831b + r4]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r10) {
            if (r10 != this) goto L6;
            return true;
        L6:
            if ((r10 instanceof DoubleArrayAsList) == false) goto L18;
            DoubleArrayAsList r11 = (DoubleArrayAsList) r10;
            int r3 = size();
            if (r11.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37830a[this.f37831b + r4] != r11.f37830a[r11.f37831b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r10);
        }

        public Double f(int r5, Double r6) {
            Preconditions.r(r5, size());
            double[] r3 = this.f37830a;
            int r4 = this.f37831b;
            double r7 = r3[r4 + r5];
            r3[r4 + r5] = ((Double) Preconditions.t(r6)).doubleValue();
            return Double.valueOf(r7);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37831b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37832c) goto L6;
            r4 = (r4 * 31) + Doubles.d(this.f37830a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r5) {
            if ((r5 instanceof Double) == false) goto L8;
            int r6 = Doubles.a(this.f37830a, ((Double) r5).doubleValue(), this.f37831b, this.f37832c);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.f37831b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r5) {
            if ((r5 instanceof Double) == false) goto L8;
            int r6 = Doubles.b(this.f37830a, ((Double) r5).doubleValue(), this.f37831b, this.f37832c);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.f37831b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Double) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37832c - this.f37831b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            double[] r3 = this.f37830a;
            int r6 = this.f37831b;
            return new DoubleArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 12);
            r3.append('[');
            r3.append(this.f37830a[this.f37831b]);
            int r4 = this.f37831b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37832c) goto L6;
            r3.append(", ");
            r3.append(this.f37830a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    private static final class DoubleConverter extends Converter<String, Double> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final DoubleConverter f37833b = null;
        private static final long serialVersionUID = 1;

        static {
            f37833b = new DoubleConverter();
        }

        private DoubleConverter() {
        }

        private Object readResolve() {
            return f37833b;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Double) r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        protected String i(Double r3) {
            return r3.toString();
        }

        protected Double j(String r3) {
            return Double.valueOf(r3);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<double[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37834a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37835b = null;

        static {
            f37834a = new LexicographicalComparator("INSTANCE", 0);
            f37835b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37834a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37835b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(double[] r3, double[] r4) {
            return f(r3, r4);
        }

        public int f(double[] r7, double[] r8) {
            int r3 = Math.min(r7.length, r8.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r5 = Double.compare(r7[r4], r8[r4]);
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
            return "Doubles.lexicographicalComparator()";
        }
    }

    static {
        f37829a = c();
    }

    static /* synthetic */ int a(double[] r3, double r4, int r5, int r6) {
        return e(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(double[] r3, double r4, int r5, int r6) {
        return f(r3, r4, r5, r6);
    }

    private static Pattern c() {
        return Pattern.compile(("[+-]?(?:NaN|Infinity|" + ("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?") + "|" + ("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?") + ")").replace("#", "+"));
    }

    public static int d(double r3) {
        return Double.valueOf(r3).hashCode();
    }

    private static int e(double[] r3, double r4, int r5, int r6) {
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

    private static int f(double[] r3, double r4, int r5, int r6) {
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
}
