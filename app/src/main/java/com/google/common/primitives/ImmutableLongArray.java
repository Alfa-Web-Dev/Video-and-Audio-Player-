package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@Immutable
@GwtCompatible
public final class ImmutableLongArray implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableLongArray f37852d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f37853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f37854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37855c;

    /* JADX INFO: renamed from: com.google.common.primitives.ImmutableLongArray$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableLongArray f37856a;

        /* synthetic */ AsList(ImmutableLongArray r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r3) {
            if (indexOf(r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        public Long d(int r3) {
            return Long.valueOf(this.f37856a.i(r3));
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if ((r8 instanceof AsList) == false) goto L7;
            return this.f37856a.equals(((AsList) r8).f37856a);
        L7:
            if ((r8 instanceof List) == true) goto L9;
            return false;
        L9:
            List r9 = (List) r8;
            if (size() == r9.size()) goto L12;
            return false;
        L12:
            int r3 = ImmutableLongArray.b(this.f37856a);
            Iterator r10 = r9.iterator();
        L14:
            if (r10.hasNext() == false) goto L22;
            Object r4 = r10.next();
            if ((r4 instanceof Long) == false) goto L21;
            int r5 = r3 + 1;
            if (ImmutableLongArray.a(this.f37856a)[r3] != ((Long) r4).longValue()) goto L21;
            r3 = r5;
        L21:
            return false;
        L22:
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f37856a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Long) == true) goto L5;
            return -1;
        L5:
            return this.f37856a.j(((Long) r4).longValue());
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Long) == true) goto L5;
            return -1;
        L5:
            return this.f37856a.n(((Long) r4).longValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37856a.o();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r3, int r4) {
            return this.f37856a.p(r3, r4).g();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f37856a.toString();
        }

        private AsList(ImmutableLongArray r3) {
            this.f37856a = r3;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long[] f37857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37858b;

        Builder(int r3) {
            this.f37858b = 0;
            this.f37857a = new long[r3];
        }

        private void c(int r3) {
            int r4 = this.f37858b + r3;
            long[] r5 = this.f37857a;
            if (r4 <= r5.length) goto L6;
            this.f37857a = Arrays.copyOf(r5, d(r5.length, r4));
            return;
        }

        private static int d(int r3, int r4) {
            if (r4 < 0) goto L10;
            int r5 = (r3 + (r3 >> 1)) + 1;
            if (r5 >= r4) goto L6;
            r5 = Integer.highestOneBit(r4 - 1) << 1;
        L6:
            if (r5 >= 0) goto L11;
            return Integer.MAX_VALUE;
        L11:
            return r5;
        L10:
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }

        public Builder a(long r4) {
            c(1);
            long[] r3 = this.f37857a;
            int r5 = this.f37858b;
            r3[r5] = r4;
            this.f37858b = r5 + 1;
            return this;
        }

        public ImmutableLongArray b() {
            if (this.f37858b == 0) goto L5;
            int r4 = 0;
            return new ImmutableLongArray(this.f37857a, r4, this.f37858b, null);
        L5:
            return ImmutableLongArray.d();
        }
    }

    static {
        f37852d = new ImmutableLongArray(new long[0]);
    }

    /* synthetic */ ImmutableLongArray(long[] r3, int r4, int r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    static /* synthetic */ long[] a(ImmutableLongArray r3) {
        return r3.f37853a;
    }

    static /* synthetic */ int b(ImmutableLongArray r3) {
        return r3.f37854b;
    }

    static /* synthetic */ ImmutableLongArray d() {
        return f37852d;
    }

    public static Builder h() {
        return new Builder(10);
    }

    private boolean m() {
        if (this.f37854b <= 0) goto L5;
        return true;
    L5:
        if (this.f37855c < this.f37853a.length) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof ImmutableLongArray) == true) goto L8;
        return false;
    L8:
        ImmutableLongArray r9 = (ImmutableLongArray) r8;
        if (o() == r9.o()) goto L11;
        return false;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= o()) goto L18;
        if (i(r3) != r9.i(r3)) goto L16;
        r3 = r3 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    }

    public List g() {
        return new AsList(this, null);
    }

    public int hashCode() {
        int r3 = this.f37854b;
        int r4 = 1;
    L4:
        if (r3 >= this.f37855c) goto L6;
        r4 = (r4 * 31) + Longs.g(this.f37853a[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    public long i(int r4) {
        Preconditions.r(r4, o());
        return this.f37853a[this.f37854b + r4];
    }

    public int j(long r5) {
        int r3 = this.f37854b;
    L4:
        if (r3 >= this.f37855c) goto L10;
        if (this.f37853a[r3] == r5) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r3 - this.f37854b;
    L10:
        return -1;
    }

    public boolean k() {
        if (this.f37855c != this.f37854b) goto L6;
        return true;
    L6:
        return false;
    }

    public int n(long r6) {
        int r3 = this.f37855c;
    L3:
        r3 = r3 - 1;
        int r4 = this.f37854b;
        if (r3 < r4) goto L10;
        if (this.f37853a[r3] != r6) goto L3;
        return r3 - r4;
    L10:
        return -1;
    }

    public int o() {
        return this.f37855c - this.f37854b;
    }

    public ImmutableLongArray p(int r4, int r5) {
        Preconditions.y(r4, r5, o());
        if (r4 == r5) goto L5;
        long[] r3 = this.f37853a;
        int r6 = this.f37854b;
        return new ImmutableLongArray(r3, r4 + r6, r6 + r5);
    L5:
        return f37852d;
    }

    public long[] q() {
        return Arrays.copyOfRange(this.f37853a, this.f37854b, this.f37855c);
    }

    public ImmutableLongArray r() {
        if (m() == true) goto L5;
        return this;
    L5:
        return new ImmutableLongArray(q());
    }

    Object readResolve() {
        if (k() == true) goto L5;
        return this;
    L5:
        return f37852d;
    }

    public String toString() {
        if (k() == false) goto L6;
        return "[]";
    L6:
        StringBuilder r3 = new StringBuilder(o() * 5);
        r3.append('[');
        r3.append(this.f37853a[this.f37854b]);
        int r4 = this.f37854b;
    L7:
        r4 = r4 + 1;
        if (r4 >= this.f37855c) goto L10;
        r3.append(", ");
        r3.append(this.f37853a[r4]);
        goto L7
    L10:
        r3.append(']');
        return r3.toString();
    }

    Object writeReplace() {
        return r();
    }

    private ImmutableLongArray(long[] r3) {
        this(r3, 0, r3.length);
    }

    private ImmutableLongArray(long[] r3, int r4, int r5) {
        this.f37853a = r3;
        this.f37854b = r4;
        this.f37855c = r5;
    }
}
