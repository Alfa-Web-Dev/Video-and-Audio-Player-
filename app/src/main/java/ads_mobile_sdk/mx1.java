package ads_mobile_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class mx1 extends i<Long> implements rk1.e, RandomAccess, wy2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f10513d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final mx1 f10514e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f10515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10516c;

    static {
        long[] r3 = new long[0];
        f10513d = r3;
        f10514e = new mx1(r3, 0, false);
    }

    private mx1(long[] r3, int r4, boolean r5) {
        super(r5);
        this.f10515b = r3;
        this.f10516c = r4;
    }

    private void a(int r5, long r6) {
        c();
        if (r5 < 0) goto L13;
        int r3 = this.f10516c;
        if (r5 > r3) goto L13;
        long[] r4 = this.f10515b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f10515b[r5] = r6;
        this.f10516c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r7 = new long[g(r4.length)];
        System.arraycopy(this.f10515b, 0, r7, 0, r5);
        System.arraycopy(this.f10515b, r5, r7, r5 + 1, this.f10516c - r5);
        this.f10515b = r7;
    L13:
        throw new IndexOutOfBoundsException(h(r5));
    }

    private void e(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f10516c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(h(r3));
    }

    private static int g(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String h(int r4) {
        return "Index:" + r4 + ", Size:" + this.f10516c;
    }

    public void add(int r3, Long r4) {
        a(r3, r4.longValue());
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> r6) {
        c();
        rk1.a(r6);
        if ((r6 instanceof mx1) == false) goto L5;
        mx1 r7 = (mx1) r6;
        int r3 = r7.f10516c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f10516c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L19;
        int r5 = r3 + r4;
        long[] r8 = this.f10515b;
        if (r5 <= r8.length) goto L16;
        if (r4 != 0) goto L15;
        this.f10515b = new long[r5];
        goto L16
    L15:
        this.f10515b = Arrays.copyOf(r8, Math.max(r5, g(r8.length)));
    L16:
        System.arraycopy(r7.f10515b, 0, this.f10515b, this.f10516c, r7.f10516c);
        this.f10516c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L19:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public long b(int r4, long r5) {
        c();
        e(r4);
        long[] r3 = this.f10515b;
        long r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void d(int r3) {
        long[] r4 = this.f10515b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f10515b = new long[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = g(r5);
        goto L10
    L12:
        this.f10515b = Arrays.copyOf(this.f10515b, r5);
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof mx1) == false) goto L8;
        mx1 r10 = (mx1) r9;
        if (this.f10516c == r10.f10516c) goto L12;
        return false;
    L12:
        long[] r11 = r10.f10515b;
        int r3 = 0;
    L14:
        if (r3 >= this.f10516c) goto L19;
        if (this.f10515b[r3] != r11[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    public long f(int r4) {
        e(r4);
        return this.f10515b[r4];
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int r3) {
        return Long.valueOf(f(r3));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f10516c) goto L6;
        r3 = (r3 * 31) + rk1.a(this.f10515b[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r3 = ((Long) r8).longValue();
        int r9 = size();
        int r4 = 0;
    L6:
        if (r4 >= r9) goto L11;
        if (this.f10515b[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public Long remove(int r6) {
        c();
        e(r6);
        long[] r3 = this.f10515b;
        long r4 = r3[r6];
        int r5 = this.f10516c;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.f10516c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r4);
    }

    @Override // java.util.AbstractList
    public void removeRange(int r3, int r4) {
        c();
        if (r4 < r3) goto L7;
        long[] r5 = this.f10515b;
        System.arraycopy(r5, r4, r5, r3, this.f10516c - r4);
        this.f10516c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Long set(int r3, Long r4) {
        return Long.valueOf(b(r3, r4.longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f10516c;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        add(r3, (Long) r4);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return set(r3, (Long) r4);
    }

    public static mx1 e() {
        return f10514e;
    }

    public boolean add(Long r3) {
        a(r3.longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return add((Long) r3);
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return remove(r3);
    }

    @Override // ads_mobile_sdk.rk1.e
    public void a(long r5) {
        c();
        int r3 = this.f10516c;
        long[] r4 = this.f10515b;
        if (r3 != r4.length) goto L5;
        long[] r6 = new long[g(r4.length)];
        System.arraycopy(this.f10515b, 0, r6, 0, this.f10516c);
        this.f10515b = r6;
    L5:
        long[] r7 = this.f10515b;
        int r8 = this.f10516c;
        this.f10516c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // ads_mobile_sdk.rk1.f
    public rk1.e a(int r4) {
        if (r4 < this.f10516c) goto L10;
        if (r4 != 0) goto L6;
        long[] r5 = f10513d;
    L8:
        return new mx1(r5, this.f10516c, true);
    L6:
        r5 = Arrays.copyOf(this.f10515b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // ads_mobile_sdk.rk1.f
    public /* bridge */ /* synthetic */ rk1.f a(int r3) {
        return a(r3);
    }
}
