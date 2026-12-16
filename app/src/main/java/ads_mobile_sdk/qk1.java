package ads_mobile_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class qk1 extends i<Integer> implements rk1.c, RandomAccess, wy2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f13123d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final qk1 f13124e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f13125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13126c;

    static {
        int[] r3 = new int[0];
        f13123d = r3;
        f13124e = new qk1(r3, 0, false);
    }

    private qk1(int[] r3, int r4, boolean r5) {
        super(r5);
        this.f13125b = r3;
        this.f13126c = r4;
    }

    private void a(int r5, int r6) {
        c();
        if (r5 < 0) goto L13;
        int r3 = this.f13126c;
        if (r5 > r3) goto L13;
        int[] r4 = this.f13125b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f13125b[r5] = r6;
        this.f13126c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r7 = new int[f(r4.length)];
        System.arraycopy(this.f13125b, 0, r7, 0, r5);
        System.arraycopy(this.f13125b, r5, r7, r5 + 1, this.f13126c - r5);
        this.f13125b = r7;
    L13:
        throw new IndexOutOfBoundsException(g(r5));
    }

    private void e(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f13126c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(g(r3));
    }

    private static int f(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String g(int r4) {
        return "Index:" + r4 + ", Size:" + this.f13126c;
    }

    public void add(int r3, Integer r4) {
        a(r3, r4.intValue());
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> r6) {
        c();
        rk1.a(r6);
        if ((r6 instanceof qk1) == false) goto L5;
        qk1 r7 = (qk1) r6;
        int r3 = r7.f13126c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f13126c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L19;
        int r5 = r3 + r4;
        int[] r8 = this.f13125b;
        if (r5 <= r8.length) goto L16;
        if (r4 != 0) goto L15;
        this.f13125b = new int[r5];
        goto L16
    L15:
        this.f13125b = Arrays.copyOf(r8, Math.max(r5, f(r8.length)));
    L16:
        System.arraycopy(r7.f13125b, 0, this.f13125b, this.f13126c, r7.f13126c);
        this.f13126c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L19:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // ads_mobile_sdk.rk1.c
    public void b(int r5) {
        c();
        int r3 = this.f13126c;
        int[] r4 = this.f13125b;
        if (r3 != r4.length) goto L5;
        int[] r6 = new int[f(r4.length)];
        System.arraycopy(this.f13125b, 0, r6, 0, this.f13126c);
        this.f13125b = r6;
    L5:
        int[] r7 = this.f13125b;
        int r8 = this.f13126c;
        this.f13126c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // ads_mobile_sdk.rk1.c
    public int c(int r3) {
        e(r3);
        return this.f13125b[r3];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void d(int r3) {
        int[] r4 = this.f13125b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f13125b = new int[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = f(r5);
        goto L10
    L12:
        this.f13125b = Arrays.copyOf(this.f13125b, r5);
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof qk1) == false) goto L8;
        qk1 r7 = (qk1) r6;
        if (this.f13126c == r7.f13126c) goto L12;
        return false;
    L12:
        int[] r8 = r7.f13125b;
        int r3 = 0;
    L14:
        if (r3 >= this.f13126c) goto L19;
        if (this.f13125b[r3] != r8[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int r3) {
        return Integer.valueOf(c(r3));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f13126c) goto L6;
        r3 = (r3 * 31) + this.f13125b[r4];
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        if ((r5 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r6 = ((Integer) r5).intValue();
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f13125b[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public Integer remove(int r5) {
        c();
        e(r5);
        int[] r3 = this.f13125b;
        int r4 = r3[r5];
        int r6 = this.f13126c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f13126c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r4);
    }

    @Override // java.util.AbstractList
    public void removeRange(int r3, int r4) {
        c();
        if (r4 < r3) goto L7;
        int[] r5 = this.f13125b;
        System.arraycopy(r5, r4, r5, r3, this.f13126c - r4);
        this.f13126c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Integer set(int r3, Integer r4) {
        return Integer.valueOf(b(r3, r4.intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13126c;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        add(r3, (Integer) r4);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return set(r3, (Integer) r4);
    }

    public static qk1 e() {
        return f13124e;
    }

    public boolean add(Integer r3) {
        b(r3.intValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return add((Integer) r3);
    }

    public int b(int r3, int r4) {
        c();
        e(r3);
        int[] r5 = this.f13125b;
        int r6 = r5[r3];
        r5[r3] = r4;
        return r6;
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return remove(r3);
    }

    @Override // ads_mobile_sdk.rk1.f
    public rk1.c a(int r4) {
        if (r4 < this.f13126c) goto L10;
        if (r4 != 0) goto L6;
        int[] r5 = f13123d;
    L8:
        return new qk1(r5, this.f13126c, true);
    L6:
        r5 = Arrays.copyOf(this.f13125b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // ads_mobile_sdk.rk1.f
    public /* bridge */ /* synthetic */ rk1.f a(int r3) {
        return a(r3);
    }
}
