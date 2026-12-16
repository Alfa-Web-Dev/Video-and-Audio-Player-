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

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Shorts extends ShortsMethodsForWeb {

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<short[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37874a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37875b = null;

        static {
            f37874a = new LexicographicalComparator("INSTANCE", 0);
            f37875b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37874a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37875b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(short[] r3, short[] r4) {
            return f(r3, r4);
        }

        public int f(short[] r5, short[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = Shorts.c(r5[r4], r6[r4]);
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
            return "Shorts.lexicographicalComparator()";
        }
    }

    @GwtCompatible
    private static class ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final short[] f37876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37878c;

        ShortArrayAsList(short[] r3, int r4, int r5) {
            this.f37876a = r3;
            this.f37877b = r4;
            this.f37878c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Short) == true) goto L5;
            return false;
        L5:
            if (Shorts.a(this.f37876a, ((Short) r4).shortValue(), this.f37877b, this.f37878c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Short d(int r3) {
            Preconditions.r(r3, size());
            return Short.valueOf(this.f37876a[this.f37877b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof ShortArrayAsList) == false) goto L18;
            ShortArrayAsList r9 = (ShortArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37876a[this.f37877b + r4] != r9.f37876a[r9.f37877b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Short f(int r4, Short r5) {
            Preconditions.r(r4, size());
            short[] r3 = this.f37876a;
            int r6 = this.f37877b;
            short r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Short) Preconditions.t(r5)).shortValue();
            return Short.valueOf(r7);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37877b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37878c) goto L6;
            r4 = (r4 * 31) + Shorts.d(this.f37876a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Short) == false) goto L8;
            int r5 = Shorts.a(this.f37876a, ((Short) r4).shortValue(), this.f37877b, this.f37878c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37877b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Short) == false) goto L8;
            int r5 = Shorts.b(this.f37876a, ((Short) r4).shortValue(), this.f37877b, this.f37878c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37877b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Short) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37878c - this.f37877b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            short[] r3 = this.f37876a;
            int r6 = this.f37877b;
            return new ShortArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 6);
            r3.append('[');
            r3.append(this.f37876a[this.f37877b]);
            int r4 = this.f37877b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37878c) goto L6;
            r3.append(", ");
            r3.append(this.f37876a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    private static final class ShortConverter extends Converter<String, Short> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final ShortConverter f37879b = null;
        private static final long serialVersionUID = 1;

        static {
            f37879b = new ShortConverter();
        }

        private ShortConverter() {
        }

        private Object readResolve() {
            return f37879b;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((Short) r3);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        protected String i(Short r3) {
            return r3.toString();
        }

        protected Short j(String r3) {
            return Short.decode(r3);
        }

        public String toString() {
            return "Shorts.stringConverter()";
        }
    }

    static /* synthetic */ int a(short[] r3, short r4, int r5, int r6) {
        return e(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(short[] r3, short r4, int r5, int r6) {
        return f(r3, r4, r5, r6);
    }

    public static int c(short r3, short r4) {
        return r3 - r4;
    }

    public static int d(short r3) {
        return r3;
    }

    private static int e(short[] r3, short r4, int r5, int r6) {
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

    private static int f(short[] r3, short r4, int r5, int r6) {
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
