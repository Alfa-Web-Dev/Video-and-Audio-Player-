package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzlo extends zzku implements RandomAccess, zzmi, zznt {
    private static final double[] zza = null;
    private double[] zzb;
    private int zzc;

    static {
        double[] r3 = new double[0];
        zza = r3;
        new zzlo(r3, 0, false);
    }

    zzlo() {
        this(zza, 0, true);
    }

    private static int zzi(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final void zzj(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzk(r3));
    }

    private final String zzk(int r5) {
        return zzkw.zza(this.zzc, r5, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        double r3 = ((Double) r7).doubleValue();
        zzcF();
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
        double[] r10 = new double[zzi(r9)];
        System.arraycopy(this.zzb, 0, r10, 0, r6);
        System.arraycopy(this.zzb, r6, r10, r4, this.zzc - r6);
        this.zzb = r10;
    L13:
        throw new IndexOutOfBoundsException(zzk(r6));
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzcF();
        byte[] r3 = zzmp.zzb;
        r6.getClass();
        if ((r6 instanceof zzlo) == false) goto L5;
        zzlo r7 = (zzlo) r6;
        int r4 = r7.zzc;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.zzc;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        double[] r9 = this.zzb;
        if (r8 <= r9.length) goto L14;
        this.zzb = Arrays.copyOf(r9, r8);
    L14:
        System.arraycopy(r7.zzb, 0, this.zzb, this.zzc, r7.zzc);
        this.zzc = r8;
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

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzlo) == false) goto L8;
        zzlo r10 = (zzlo) r9;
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

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        long r5 = Double.doubleToLongBits(this.zzb[r3]);
        byte[] r6 = zzmp.zzb;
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

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zzcF();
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
        zzcF();
        if (r4 < r3) goto L7;
        double[] r5 = this.zzb;
        System.arraycopy(r5, r4, r5, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        double r3 = ((Double) r6).doubleValue();
        zzcF();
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

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final zzmi zzd(int r4) {
        if (r4 < this.zzc) goto L10;
        if (r4 != 0) goto L6;
        double[] r5 = zza;
    L8:
        return new zzlo(r5, this.zzc, true);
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
        zzcF();
        int r3 = this.zzc;
        int r4 = this.zzb.length;
        if (r3 != r4) goto L5;
        double[] r6 = new double[zzi(r4)];
        System.arraycopy(this.zzb, 0, r6, 0, this.zzc);
        this.zzb = r6;
    L5:
        double[] r7 = this.zzb;
        int r8 = this.zzc;
        this.zzc = r8 + 1;
        r7[r8] = r5;
    }

    @Override // com.google.android.gms.internal.measurement.zzmo, com.google.android.gms.internal.measurement.zzmh
    public final /* bridge */ /* synthetic */ zzmo zzg(int r3) {
        return zzd(r3);
    }

    final void zzh(int r3) {
        int r4 = this.zzb.length;
        if (r3 > r4) goto L5;
        return;
    L5:
        if (r4 == 0) goto L10;
    L6:
        if (r4 >= r3) goto L8;
        r4 = zzi(r4);
        goto L6
    L8:
        this.zzb = Arrays.copyOf(this.zzb, r4);
        return;
    L10:
        this.zzb = new double[Math.max(r3, 10)];
    }

    private zzlo(double[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzf(((Double) r3).doubleValue());
        return true;
    }
}
