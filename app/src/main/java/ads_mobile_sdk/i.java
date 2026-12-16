package ads_mobile_sdk;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
abstract class i<E> extends AbstractList<E> implements rk1.f<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6659a;

    public i() {
        this(true);
    }

    private void d() {
        throw new UnsupportedOperationException();
    }

    @Override // ads_mobile_sdk.rk1.f
    public final void a() {
        if (this.f6659a == false) goto L6;
        this.f6659a = false;
        return;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection<? extends E> r4) {
        c();
        return super.addAll(r3, r4);
    }

    @Override // ads_mobile_sdk.rk1.f
    public boolean b() {
        return this.f6659a;
    }

    public final void c() {
        if (this.f6659a == true) goto L6;
        d();
        return;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        c();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r8 = (List) r7;
        int r3 = size();
        if (r3 == r8.size()) goto L15;
        return false;
    L15:
        int r4 = 0;
    L16:
        if (r4 >= r3) goto L21;
        if (get(r4).equals(r8.get(r4)) == false) goto L19;
        r4 = r4 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract E remove(int r3);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        c();
        int r4 = indexOf(r3);
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        remove(r4);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> r3) {
        c();
        return super.removeAll(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> r3) {
        c();
        return super.retainAll(r3);
    }

    public i(boolean r3) {
        this.f6659a = r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> r3) {
        c();
        return super.addAll(r3);
    }
}
