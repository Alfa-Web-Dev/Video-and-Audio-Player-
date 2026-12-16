package ads_mobile_sdk;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class l03<E> extends i<E> implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f9007d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l03<Object> f9008e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f9009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9010c;

    static {
        Object[] r3 = new Object[0];
        f9007d = r3;
        f9008e = new l03(r3, 0, false);
    }

    private l03(E[] r3, int r4, boolean r5) {
        super(r5);
        this.f9009b = r3;
        this.f9010c = r4;
    }

    private static <E> E[] d(int r3) {
        return (E[]) new Object[r3];
    }

    private void f(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f9010c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(h(r3));
    }

    private static int g(int r3) {
        return ((r3 * 3) / 2) + 1;
    }

    private String h(int r4) {
        return "Index:" + r4 + ", Size:" + this.f9010c;
    }

    @Override // ads_mobile_sdk.rk1.f
    public /* bridge */ /* synthetic */ rk1.f a(int r3) {
        return i(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r5, E r6) {
        c();
        if (r5 < 0) goto L13;
        int r3 = this.f9010c;
        if (r5 > r3) goto L13;
        E[] r4 = this.f9009b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f9009b[r5] = r6;
        this.f9010c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        E[] r7 = (E[]) d(g(r4.length));
        System.arraycopy(this.f9009b, 0, r7, 0, r5);
        System.arraycopy(this.f9009b, r5, r7, r5 + 1, this.f9010c - r5);
        this.f9009b = r7;
    L13:
        throw new IndexOutOfBoundsException(h(r5));
    }

    public void e(int r3) {
        E[] r4 = this.f9009b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f9009b = (E[]) new Object[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = g(r5);
        goto L10
    L12:
        this.f9009b = (E[]) Arrays.copyOf(this.f9009b, r5);
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r3 = (List) r7;
        int r4 = size();
        if (r4 == r3.size()) goto L16;
        return false;
    L16:
        if ((r7 instanceof l03) == false) goto L24;
        l03 r8 = (l03) r7;
        int r5 = 0;
    L18:
        if (r5 >= r4) goto L23;
        if (this.f9009b[r5].equals(r8.f9009b[r5]) == false) goto L21;
        r5 = r5 + 1;
        goto L18
    L21:
        return false;
    L23:
        return true;
    L24:
        int r9 = 0;
    L25:
        if (r9 >= r4) goto L30;
        if (this.f9009b[r9].equals(r3.get(r9)) == false) goto L28;
        r9 = r9 + 1;
        goto L25
    L28:
        return false;
    L30:
        return true;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        f(r3);
        return this.f9009b[r3];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = size();
        int r4 = 1;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4 = (r4 * 31) + this.f9009b[r5].hashCode();
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    public l03<E> i(int r4) {
        if (r4 < this.f9010c) goto L10;
        if (r4 != 0) goto L6;
        Object[] r5 = f9007d;
    L8:
        return new l03(r5, this.f9010c, true);
    L6:
        r5 = Arrays.copyOf(this.f9009b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public E remove(int r5) {
        c();
        f(r5);
        E[] r3 = this.f9009b;
        E r4 = r3[r5];
        int r6 = this.f9010c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f9010c--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int r3, E r4) {
        c();
        f(r3);
        E[] r5 = this.f9009b;
        E r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9010c;
    }

    public static <E> l03<E> e() {
        return (l03<E>) f9008e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r4) {
        c();
        int r3 = this.f9010c;
        E[] r5 = this.f9009b;
        if (r3 != r5.length) goto L5;
        this.f9009b = (E[]) Arrays.copyOf(this.f9009b, g(r5.length));
    L5:
        E[] r6 = this.f9009b;
        int r7 = this.f9010c;
        this.f9010c = r7 + 1;
        r6[r7] = r4;
        ((AbstractList) this).modCount++;
        return true;
    }
}
