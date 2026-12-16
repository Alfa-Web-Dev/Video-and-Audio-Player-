package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class CartesianList<E> extends AbstractList<List<E>> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ImmutableList f36192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int[] f36193b;

    static /* synthetic */ ImmutableList a(CartesianList r3) {
        return r3.f36192a;
    }

    static /* synthetic */ int d(CartesianList r3, int r4, int r5) {
        return r3.f(r4, r5);
    }

    private int f(int r3, int r4) {
        return (r3 / this.f36193b[r4 + 1]) % ((List) this.f36192a.get(r4)).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r5) {
        if ((r5 instanceof List) == true) goto L5;
        return false;
    L5:
        List r6 = (List) r5;
        if (r6.size() == this.f36192a.size()) goto L8;
        return false;
    L8:
        Iterator<E> r7 = r6.iterator();
        int r3 = 0;
    L10:
        if (r7.hasNext() == false) goto L15;
        if (((List) this.f36192a.get(r3)).contains(r7.next()) == false) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        return false;
    L15:
        return true;
    }

    public ImmutableList e(final int r3) {
        Preconditions.r(r3, size());
        return new AnonymousClass1(this, r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return e(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r6) {
        if ((r6 instanceof List) == true) goto L5;
        return -1;
    L5:
        List r7 = (List) r6;
        if (r7.size() == this.f36192a.size()) goto L8;
        return -1;
    L8:
        ListIterator<E> r8 = r7.listIterator();
        int r3 = 0;
    L10:
        if (r8.hasNext() == false) goto L15;
        int r4 = r8.nextIndex();
        int r5 = ((List) this.f36192a.get(r4)).indexOf(r8.next());
        if (r5 == (-1)) goto L13;
        r3 = r3 + (r5 * this.f36193b[r4 + 1]);
        goto L10
    L13:
        return -1;
    L15:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r6) {
        if ((r6 instanceof List) == true) goto L5;
        return -1;
    L5:
        List r7 = (List) r6;
        if (r7.size() == this.f36192a.size()) goto L8;
        return -1;
    L8:
        ListIterator<E> r8 = r7.listIterator();
        int r3 = 0;
    L10:
        if (r8.hasNext() == false) goto L15;
        int r4 = r8.nextIndex();
        int r5 = ((List) this.f36192a.get(r4)).lastIndexOf(r8.next());
        if (r5 == (-1)) goto L13;
        r3 = r3 + (r5 * this.f36193b[r4 + 1]);
        goto L10
    L13:
        return -1;
    L15:
        return r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36193b[0];
    }
}
