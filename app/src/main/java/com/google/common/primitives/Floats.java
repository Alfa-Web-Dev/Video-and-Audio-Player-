package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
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
public final class Floats extends FloatsMethodsForWeb {

    @GwtCompatible
    private static class FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float[] f37836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37838c;

        FloatArrayAsList(float[] r3, int r4, int r5) {
            this.f37836a = r3;
            this.f37837b = r4;
            this.f37838c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Float) == true) goto L5;
            return false;
        L5:
            if (Floats.a(this.f37836a, ((Float) r4).floatValue(), this.f37837b, this.f37838c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Float d(int r3) {
            Preconditions.r(r3, size());
            return Float.valueOf(this.f37836a[this.f37837b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof FloatArrayAsList) == false) goto L18;
            FloatArrayAsList r9 = (FloatArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37836a[this.f37837b + r4] != r9.f37836a[r9.f37837b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Float f(int r4, Float r5) {
            Preconditions.r(r4, size());
            float[] r3 = this.f37836a;
            int r6 = this.f37837b;
            float r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Float) Preconditions.t(r5)).floatValue();
            return Float.valueOf(r7);
        }

        float[] g() {
            return Arrays.copyOfRange(this.f37836a, this.f37837b, this.f37838c);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37837b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37838c) goto L6;
            r4 = (r4 * 31) + Floats.c(this.f37836a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Float) == false) goto L8;
            int r5 = Floats.a(this.f37836a, ((Float) r4).floatValue(), this.f37837b, this.f37838c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37837b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Float) == false) goto L8;
            int r5 = Floats.b(this.f37836a, ((Float) r4).floatValue(), this.f37837b, this.f37838c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37837b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Float) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37838c - this.f37837b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            float[] r3 = this.f37836a;
            int r6 = this.f37837b;
            return new FloatArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 12);
            r3.append('[');
            r3.append(this.f37836a[this.f37837b]);
            int r4 = this.f37837b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37838c) goto L6;
            r3.append(", ");
            r3.append(this.f37836a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    private static final class FloatConverter extends Converter<String, Float> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final FloatConverter f37839b = null;
        private static final long serialVersionUID = 1;

        static {
            f37839b = new FloatConverter();
        }

        private FloatConverter() {
        }

        private Object readResolve() {
            return f37839b;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Float) r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        protected String i(Float r3) {
            return r3.toString();
        }

        protected Float j(String r3) {
            return Float.valueOf(r3);
        }

        public String toString() {
            return "Floats.stringConverter()";
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<float[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37840a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37841b = null;

        static {
            f37840a = new LexicographicalComparator("INSTANCE", 0);
            f37841b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37840a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37841b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(float[] r3, float[] r4) {
            return f(r3, r4);
        }

        public int f(float[] r5, float[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = Float.compare(r5[r4], r6[r4]);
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
            return "Floats.lexicographicalComparator()";
        }
    }

    static /* synthetic */ int a(float[] r3, float r4, int r5, int r6) {
        return d(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(float[] r3, float r4, int r5, int r6) {
        return e(r3, r4, r5, r6);
    }

    public static int c(float r3) {
        return Float.valueOf(r3).hashCode();
    }

    private static int d(float[] r3, float r4, int r5, int r6) {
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

    private static int e(float[] r3, float r4, int r5, int r6) {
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

    public static float[] f(Collection r4) {
        if ((r4 instanceof FloatArrayAsList) == true) goto L5;
        Object[] r5 = r4.toArray();
        int r3 = r5.length;
        float[] r6 = new float[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L9;
        r6[r7] = ((Number) Preconditions.t(r5[r7])).floatValue();
        r7 = r7 + 1;
        goto L7
    L9:
        return r6;
    L5:
        return ((FloatArrayAsList) r4).g();
    }
}
