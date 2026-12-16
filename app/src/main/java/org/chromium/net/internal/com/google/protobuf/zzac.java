package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class zzac extends zze implements RandomAccess, zzax {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double[] f98341d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f98342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f98343c;

    static {
        double[] r3 = new double[0];
        f98341d = r3;
        new zzac(r3, 0, false);
    }

    private zzac(double[] r3, int r4, boolean r5) {
        super(r5);
        this.f98342b = r3;
        this.f98343c = r4;
    }

    private final String g(int r3) {
        return "Index:" + r3 + ", Size:" + this.f98343c;
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f98343c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(g(r3));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        double r3 = ((Double) r7).doubleValue();
        zza();
        if (r6 < 0) goto L13;
        int r8 = this.f98343c;
        if (r6 > r8) goto L13;
        int r4 = r6 + 1;
        double[] r5 = this.f98342b;
        int r9 = r5.length;
        if (r8 >= r9) goto L9;
        System.arraycopy(r5, r6, r5, r4, r8 - r6);
    L10:
        this.f98342b[r6] = r3;
        this.f98343c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r10 = new double[Math.max(((r9 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98342b, 0, r10, 0, r6);
        System.arraycopy(this.f98342b, r6, r10, r4, this.f98343c - r6);
        this.f98342b = r10;
    L13:
        throw new IndexOutOfBoundsException(g(r6));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzay.f98393a;
        r6.getClass();
        if ((r6 instanceof zzac) == false) goto L5;
        zzac r7 = (zzac) r6;
        int r4 = r7.f98343c;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.f98343c;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        double[] r9 = this.f98342b;
        if (r8 <= r9.length) goto L14;
        this.f98342b = Arrays.copyOf(r9, r8);
    L14:
        System.arraycopy(r7.f98342b, 0, this.f98342b, this.f98343c, r7.f98343c);
        this.f98343c = r8;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final double e(int r4) {
        zzh(r4);
        return this.f98342b[r4];
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzac) == false) goto L8;
        zzac r10 = (zzac) r9;
        if (this.f98343c == r10.f98343c) goto L12;
        return false;
    L12:
        double[] r11 = r10.f98342b;
        int r3 = 0;
    L14:
        if (r3 >= this.f98343c) goto L19;
        if (Double.doubleToLongBits(this.f98342b[r3]) != Double.doubleToLongBits(r11[r3])) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    public final void f(double r5) {
        zza();
        int r3 = this.f98343c;
        int r4 = this.f98342b.length;
        if (r3 != r4) goto L5;
        double[] r6 = new double[Math.max(((r4 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98342b, 0, r6, 0, this.f98343c);
        this.f98342b = r6;
    L5:
        double[] r7 = this.f98342b;
        int r8 = this.f98343c;
        this.f98343c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r4) {
        zzh(r4);
        return Double.valueOf(this.f98342b[r4]);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.f98343c) goto L6;
        long r5 = Double.doubleToLongBits(this.f98342b[r3]);
        byte[] r6 = zzay.f98393a;
        r4 = (r4 * 31) + ((int) (r5 ^ (r5 >>> 32)));
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Double) == true) goto L5;
        return -1;
    L5:
        double r3 = ((Double) r8).doubleValue();
        int r9 = this.f98343c;
        int r4 = 0;
    L6:
        if (r4 >= r9) goto L11;
        if (this.f98342b[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzh(r6);
        double[] r3 = this.f98342b;
        double r4 = r3[r6];
        int r5 = this.f98343c;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.f98343c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        double[] r5 = this.f98342b;
        System.arraycopy(r5, r4, r5, r3, this.f98343c - r4);
        this.f98343c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        double r3 = ((Double) r6).doubleValue();
        zza();
        zzh(r5);
        double[] r7 = this.f98342b;
        double r4 = r7[r5];
        r7[r5] = r3;
        return Double.valueOf(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f98343c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzax
    public final /* bridge */ /* synthetic */ zzax zzd(int r4) {
        if (r4 < this.f98343c) goto L10;
        if (r4 != 0) goto L6;
        double[] r5 = f98341d;
    L8:
        return new zzac(r5, this.f98343c, true);
    L6:
        r5 = Arrays.copyOf(this.f98342b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        f(((Double) r3).doubleValue());
        return true;
    }
}
