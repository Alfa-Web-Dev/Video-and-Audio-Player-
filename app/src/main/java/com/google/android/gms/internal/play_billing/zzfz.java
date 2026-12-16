package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzfz extends zzfb implements RandomAccess, zzgu {
    private static final double[] zza = null;
    private double[] zzb;
    private int zzc;

    static {
        double[] r3 = new double[0];
        zza = r3;
        new zzfz(r3, 0, false);
    }

    zzfz() {
        this(zza, 0, true);
    }

    private static int zzh(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final String zzi(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzj(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzi(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        double r3 = ((Double) r7).doubleValue();
        zza();
        if (r6 < 0) goto L13;
        int r8 = this.zzc;
        if (r6 > r8) goto L13;
        int r4 = r6 + 1;
        double[] r5 = this.zzb;
        int r9 = r5.length;
        if (r8 >= r9) goto L9;
        System.arraycopy(r5, r6, r5, r4, r8 - r6);
    L10:
        this.zzb[r6] = r3;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r10 = new double[zzh(r9)];
        System.arraycopy(this.zzb, 0, r10, 0, r6);
        System.arraycopy(this.zzb, r6, r10, r4, this.zzc - r6);
        this.zzb = r10;
    L13:
        throw new IndexOutOfBoundsException(zzi(r6));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        r6.getClass();
        if ((r6 instanceof zzfz) == false) goto L5;
        zzfz r7 = (zzfz) r6;
        int r3 = r7.zzc;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.zzc;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        double[] r8 = this.zzb;
        if (r5 <= r8.length) goto L14;
        this.zzb = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.zzb, 0, this.zzb, this.zzc, r7.zzc);
        this.zzc = r5;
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

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzfz) == false) goto L8;
        zzfz r10 = (zzfz) r9;
        if (this.zzc == r10.zzc) goto L12;
        return false;
    L12:
        double[] r11 = r10.zzb;
        int r3 = 0;
    L14:
        if (r3 >= this.zzc) goto L19;
        if (Double.doubleToLongBits(this.zzb[r3]) != Double.doubleToLongBits(r11[r3])) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r4) {
        zzj(r4);
        return Double.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        long r5 = Double.doubleToLongBits(this.zzb[r3]);
        byte[] r6 = zzgv.zza;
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
        int r9 = this.zzc;
        int r4 = 0;
    L6:
        if (r4 >= r9) goto L11;
        if (this.zzb[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzj(r6);
        double[] r3 = this.zzb;
        double r4 = r3[r6];
        int r5 = this.zzc;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        double[] r5 = this.zzb;
        System.arraycopy(r5, r4, r5, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        double r3 = ((Double) r6).doubleValue();
        zza();
        zzj(r5);
        double[] r7 = this.zzb;
        double r4 = r7[r5];
        r7[r5] = r3;
        return Double.valueOf(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final /* bridge */ /* synthetic */ zzgu zzd(int r4) {
        if (r4 < this.zzc) goto L10;
        if (r4 != 0) goto L6;
        double[] r5 = zza;
    L8:
        return new zzfz(r5, this.zzc, true);
    L6:
        r5 = Arrays.copyOf(this.zzb, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final double zze(int r4) {
        zzj(r4);
        return this.zzb[r4];
    }

    public final void zzf(double r5) {
        zza();
        int r3 = this.zzc;
        int r4 = this.zzb.length;
        if (r3 != r4) goto L5;
        double[] r6 = new double[zzh(r4)];
        System.arraycopy(this.zzb, 0, r6, 0, this.zzc);
        this.zzb = r6;
    L5:
        double[] r7 = this.zzb;
        int r8 = this.zzc;
        this.zzc = r8 + 1;
        r7[r8] = r5;
    }

    final void zzg(int r3) {
        int r4 = this.zzb.length;
        if (r3 > r4) goto L5;
        return;
    L5:
        if (r4 == 0) goto L10;
    L6:
        if (r4 >= r3) goto L8;
        r4 = zzh(r4);
        goto L6
    L8:
        this.zzb = Arrays.copyOf(this.zzb, r4);
        return;
    L10:
        this.zzb = new double[Math.max(r3, 10)];
    }

    private zzfz(double[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzf(((Double) r3).doubleValue());
        return true;
    }
}
