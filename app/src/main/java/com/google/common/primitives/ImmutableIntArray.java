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
public final class ImmutableIntArray implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableIntArray f37847d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f37848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f37849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37850c;

    /* JADX INFO: renamed from: com.google.common.primitives.ImmutableIntArray$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableIntArray f37851a;

        /* synthetic */ AsList(ImmutableIntArray r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r3) {
            if (indexOf(r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        public Integer d(int r3) {
            return Integer.valueOf(this.f37851a.g(r3));
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r6) {
            if ((r6 instanceof AsList) == false) goto L7;
            return this.f37851a.equals(((AsList) r6).f37851a);
        L7:
            if ((r6 instanceof List) == true) goto L9;
            return false;
        L9:
            List r7 = (List) r6;
            if (size() == r7.size()) goto L12;
            return false;
        L12:
            int r3 = ImmutableIntArray.b(this.f37851a);
            Iterator r8 = r7.iterator();
        L14:
            if (r8.hasNext() == false) goto L22;
            Object r4 = r8.next();
            if ((r4 instanceof Integer) == false) goto L21;
            int r5 = r3 + 1;
            if (ImmutableIntArray.a(this.f37851a)[r3] != ((Integer) r4).intValue()) goto L21;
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
            return this.f37851a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r3) {
            if ((r3 instanceof Integer) == true) goto L5;
            return -1;
        L5:
            return this.f37851a.h(((Integer) r3).intValue());
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r3) {
            if ((r3 instanceof Integer) == true) goto L5;
            return -1;
        L5:
            return this.f37851a.k(((Integer) r3).intValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37851a.m();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r3, int r4) {
            return this.f37851a.o(r3, r4).d();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f37851a.toString();
        }

        private AsList(ImmutableIntArray r3) {
            this.f37851a = r3;
        }
    }

    public static final class Builder {
    }

    static {
        f37847d = new ImmutableIntArray(new int[0]);
    }

    private ImmutableIntArray(int[] r3) {
        this(r3, 0, r3.length);
    }

    static /* synthetic */ int[] a(ImmutableIntArray r3) {
        return r3.f37848a;
    }

    static /* synthetic */ int b(ImmutableIntArray r3) {
        return r3.f37849b;
    }

    public static ImmutableIntArray f(int[] r3) {
        if (r3.length != 0) goto L7;
        return f37847d;
    L7:
        return new ImmutableIntArray(Arrays.copyOf(r3, r3.length));
    }

    private boolean j() {
        if (this.f37849b <= 0) goto L5;
        return true;
    L5:
        if (this.f37850c < this.f37848a.length) goto L11;
        return false;
    L11:
        return true;
    }

    public static ImmutableIntArray n() {
        return f37847d;
    }

    public List d() {
        return new AsList(this, null);
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof ImmutableIntArray) == true) goto L8;
        return false;
    L8:
        ImmutableIntArray r7 = (ImmutableIntArray) r6;
        if (m() == r7.m()) goto L11;
        return false;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= m()) goto L18;
        if (g(r3) != r7.g(r3)) goto L16;
        r3 = r3 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    }

    public int g(int r3) {
        Preconditions.r(r3, m());
        return this.f37848a[this.f37849b + r3];
    }

    public int h(int r3) {
        int r4 = this.f37849b;
    L4:
        if (r4 >= this.f37850c) goto L10;
        if (this.f37848a[r4] == r3) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return r4 - this.f37849b;
    L10:
        return -1;
    }

    public int hashCode() {
        int r3 = this.f37849b;
        int r4 = 1;
    L4:
        if (r3 >= this.f37850c) goto L6;
        r4 = (r4 * 31) + Ints.j(this.f37848a[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    public boolean i() {
        if (this.f37850c != this.f37849b) goto L6;
        return true;
    L6:
        return false;
    }

    public int k(int r4) {
        int r3 = this.f37850c;
    L3:
        r3 = r3 - 1;
        int r5 = this.f37849b;
        if (r3 < r5) goto L10;
        if (this.f37848a[r3] != r4) goto L3;
        return r3 - r5;
    L10:
        return -1;
    }

    public int m() {
        return this.f37850c - this.f37849b;
    }

    public ImmutableIntArray o(int r4, int r5) {
        Preconditions.y(r4, r5, m());
        if (r4 == r5) goto L5;
        int[] r3 = this.f37848a;
        int r6 = this.f37849b;
        return new ImmutableIntArray(r3, r4 + r6, r6 + r5);
    L5:
        return f37847d;
    }

    public int[] p() {
        return Arrays.copyOfRange(this.f37848a, this.f37849b, this.f37850c);
    }

    public ImmutableIntArray q() {
        if (j() == true) goto L5;
        return this;
    L5:
        return new ImmutableIntArray(p());
    }

    Object readResolve() {
        if (i() == true) goto L5;
        return this;
    L5:
        return f37847d;
    }

    public String toString() {
        if (i() == false) goto L6;
        return "[]";
    L6:
        StringBuilder r3 = new StringBuilder(m() * 5);
        r3.append('[');
        r3.append(this.f37848a[this.f37849b]);
        int r4 = this.f37849b;
    L7:
        r4 = r4 + 1;
        if (r4 >= this.f37850c) goto L10;
        r3.append(", ");
        r3.append(this.f37848a[r4]);
        goto L7
    L10:
        r3.append(']');
        return r3.toString();
    }

    Object writeReplace() {
        return q();
    }

    private ImmutableIntArray(int[] r3, int r4, int r5) {
        this.f37848a = r3;
        this.f37849b = r4;
        this.f37850c = r5;
    }
}
