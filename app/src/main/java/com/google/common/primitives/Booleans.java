package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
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
public final class Booleans {

    @GwtCompatible
    private static class BooleanArrayAsList extends AbstractList<Boolean> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean[] f37811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37813c;

        BooleanArrayAsList(boolean[] r3, int r4, int r5) {
            this.f37811a = r3;
            this.f37812b = r4;
            this.f37813c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Boolean) == true) goto L5;
            return false;
        L5:
            if (Booleans.a(this.f37811a, ((Boolean) r4).booleanValue(), this.f37812b, this.f37813c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Boolean d(int r3) {
            Preconditions.r(r3, size());
            return Boolean.valueOf(this.f37811a[this.f37812b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof BooleanArrayAsList) == false) goto L18;
            BooleanArrayAsList r9 = (BooleanArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37811a[this.f37812b + r4] != r9.f37811a[r9.f37812b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Boolean f(int r4, Boolean r5) {
            Preconditions.r(r4, size());
            boolean[] r3 = this.f37811a;
            int r6 = this.f37812b;
            boolean r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Boolean) Preconditions.t(r5)).booleanValue();
            return Boolean.valueOf(r7);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37812b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37813c) goto L6;
            r4 = (r4 * 31) + Booleans.e(this.f37811a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Boolean) == false) goto L8;
            int r5 = Booleans.a(this.f37811a, ((Boolean) r4).booleanValue(), this.f37812b, this.f37813c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37812b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Boolean) == false) goto L8;
            int r5 = Booleans.b(this.f37811a, ((Boolean) r4).booleanValue(), this.f37812b, this.f37813c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37812b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Boolean) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37813c - this.f37812b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            boolean[] r3 = this.f37811a;
            int r6 = this.f37812b;
            return new BooleanArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 7);
            if (this.f37811a[this.f37812b] == false) goto L5;
            String r4 = "[true";
        L6:
            r3.append(r4);
            int r5 = this.f37812b;
        L7:
            r5 = r5 + 1;
            if (r5 >= this.f37813c) goto L14;
            if (this.f37811a[r5] == false) goto L12;
            String r6 = ", true";
        L13:
            r3.append(r6);
            goto L7
        L12:
            r6 = ", false";
            goto L13
        L14:
            r3.append(']');
            return r3.toString();
        L5:
            r4 = "[false";
            goto L6
        }
    }

    private static final enum BooleanComparator extends Enum<BooleanComparator> implements Comparator<Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final BooleanComparator f37814c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final BooleanComparator f37815d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ BooleanComparator[] f37816e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f37818b;

        static {
            f37814c = new BooleanComparator("TRUE_FIRST", 0, 1, "Booleans.trueFirst()");
            f37815d = new BooleanComparator("FALSE_FIRST", 1, -1, "Booleans.falseFirst()");
            f37816e = d();
        }

        private BooleanComparator(String r3, int r4, int r5, String r6) {
            super(r3, r4);
            this.f37817a = r5;
            this.f37818b = r6;
        }

        private static /* synthetic */ BooleanComparator[] d() {
            return new BooleanComparator[]{f37814c, f37815d};
        }

        public static BooleanComparator valueOf(String r3) {
            return (BooleanComparator) Enum.valueOf(BooleanComparator.class, r3);
        }

        public static BooleanComparator[] values() {
            return (BooleanComparator[]) f37816e.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Boolean r3, Boolean r4) {
            return f(r3, r4);
        }

        public int f(Boolean r3, Boolean r4) {
            int r5 = 0;
            if (r3.booleanValue() == false) goto L5;
            int r6 = this.f37817a;
        L7:
            if (r4.booleanValue() == false) goto L10;
            r5 = this.f37817a;
        L10:
            return r5 - r6;
        L5:
            r6 = 0;
            goto L7
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f37818b;
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<boolean[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37819a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37820b = null;

        static {
            f37819a = new LexicographicalComparator("INSTANCE", 0);
            f37820b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37819a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37820b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(boolean[] r3, boolean[] r4) {
            return f(r3, r4);
        }

        public int f(boolean[] r5, boolean[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = Booleans.c(r5[r4], r6[r4]);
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
            return "Booleans.lexicographicalComparator()";
        }
    }

    static /* synthetic */ int a(boolean[] r3, boolean r4, int r5, int r6) {
        return f(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(boolean[] r3, boolean r4, int r5, int r6) {
        return g(r3, r4, r5, r6);
    }

    public static int c(boolean r3, boolean r4) {
        if (r3 != r4) goto L5;
        return 0;
    L5:
        if (r3 == false) goto L8;
        return 1;
    L8:
        return -1;
    }

    public static boolean d(boolean[] r4, boolean r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r4[r6] == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static int e(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    private static int f(boolean[] r3, boolean r4, int r5, int r6) {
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

    private static int g(boolean[] r3, boolean r4, int r5, int r6) {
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
