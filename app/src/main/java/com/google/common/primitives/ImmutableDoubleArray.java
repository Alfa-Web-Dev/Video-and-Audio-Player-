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
public final class ImmutableDoubleArray implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableDoubleArray f37842d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f37843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f37844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37845c;

    /* JADX INFO: renamed from: com.google.common.primitives.ImmutableDoubleArray$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableDoubleArray f37846a;

        /* synthetic */ AsList(ImmutableDoubleArray r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r3) {
            if (indexOf(r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        public Double d(int r3) {
            return Double.valueOf(this.f37846a.h(r3));
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if ((r8 instanceof AsList) == false) goto L7;
            return this.f37846a.equals(((AsList) r8).f37846a);
        L7:
            if ((r8 instanceof List) == true) goto L9;
            return false;
        L9:
            List r9 = (List) r8;
            if (size() == r9.size()) goto L12;
            return false;
        L12:
            int r3 = ImmutableDoubleArray.b(this.f37846a);
            Iterator r10 = r9.iterator();
        L14:
            if (r10.hasNext() == false) goto L22;
            Object r4 = r10.next();
            if ((r4 instanceof Double) == false) goto L21;
            int r5 = r3 + 1;
            if (ImmutableDoubleArray.c(ImmutableDoubleArray.a(this.f37846a)[r3], ((Double) r4).doubleValue()) == false) goto L21;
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
            return this.f37846a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Double) == true) goto L5;
            return -1;
        L5:
            return this.f37846a.i(((Double) r4).doubleValue());
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Double) == true) goto L5;
            return -1;
        L5:
            return this.f37846a.m(((Double) r4).doubleValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37846a.n();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r3, int r4) {
            return this.f37846a.o(r3, r4).g();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f37846a.toString();
        }

        private AsList(ImmutableDoubleArray r3) {
            this.f37846a = r3;
        }
    }

    public static final class Builder {
    }

    static {
        f37842d = new ImmutableDoubleArray(new double[0]);
    }

    private ImmutableDoubleArray(double[] r3) {
        this(r3, 0, r3.length);
    }

    static /* synthetic */ double[] a(ImmutableDoubleArray r3) {
        return r3.f37843a;
    }

    static /* synthetic */ int b(ImmutableDoubleArray r3) {
        return r3.f37844b;
    }

    static /* synthetic */ boolean c(double r3, double r4) {
        return d(r3, r4);
    }

    private static boolean d(double r3, double r4) {
        if (Double.doubleToLongBits(r3) != Double.doubleToLongBits(r4)) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean k() {
        if (this.f37844b <= 0) goto L5;
        return true;
    L5:
        if (this.f37845c < this.f37843a.length) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof ImmutableDoubleArray) == true) goto L8;
        return false;
    L8:
        ImmutableDoubleArray r9 = (ImmutableDoubleArray) r8;
        if (n() == r9.n()) goto L11;
        return false;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= n()) goto L18;
        if (d(h(r3), r9.h(r3)) == false) goto L16;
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

    public double h(int r4) {
        Preconditions.r(r4, n());
        return this.f37843a[this.f37844b + r4];
    }

    public int hashCode() {
        int r3 = this.f37844b;
        int r4 = 1;
    L4:
        if (r3 >= this.f37845c) goto L6;
        r4 = (r4 * 31) + Doubles.d(this.f37843a[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    public int i(double r5) {
        int r3 = this.f37844b;
    L4:
        if (r3 >= this.f37845c) goto L10;
        if (d(this.f37843a[r3], r5) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r3 - this.f37844b;
    L10:
        return -1;
    }

    public boolean j() {
        if (this.f37845c != this.f37844b) goto L6;
        return true;
    L6:
        return false;
    }

    public int m(double r5) {
        int r3 = this.f37845c;
    L3:
        r3 = r3 - 1;
        if (r3 < this.f37844b) goto L10;
        if (d(this.f37843a[r3], r5) == false) goto L3;
        return r3 - this.f37844b;
    L10:
        return -1;
    }

    public int n() {
        return this.f37845c - this.f37844b;
    }

    public ImmutableDoubleArray o(int r4, int r5) {
        Preconditions.y(r4, r5, n());
        if (r4 == r5) goto L5;
        double[] r3 = this.f37843a;
        int r6 = this.f37844b;
        return new ImmutableDoubleArray(r3, r4 + r6, r6 + r5);
    L5:
        return f37842d;
    }

    public double[] p() {
        return Arrays.copyOfRange(this.f37843a, this.f37844b, this.f37845c);
    }

    public ImmutableDoubleArray q() {
        if (k() == true) goto L5;
        return this;
    L5:
        return new ImmutableDoubleArray(p());
    }

    Object readResolve() {
        if (j() == true) goto L5;
        return this;
    L5:
        return f37842d;
    }

    public String toString() {
        if (j() == false) goto L6;
        return "[]";
    L6:
        StringBuilder r3 = new StringBuilder(n() * 5);
        r3.append('[');
        r3.append(this.f37843a[this.f37844b]);
        int r4 = this.f37844b;
    L7:
        r4 = r4 + 1;
        if (r4 >= this.f37845c) goto L10;
        r3.append(", ");
        r3.append(this.f37843a[r4]);
        goto L7
    L10:
        r3.append(']');
        return r3.toString();
    }

    Object writeReplace() {
        return q();
    }

    private ImmutableDoubleArray(double[] r3, int r4, int r5) {
        this.f37843a = r3;
        this.f37844b = r4;
        this.f37845c = r5;
    }
}
