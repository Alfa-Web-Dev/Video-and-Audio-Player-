package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzna extends zzku implements RandomAccess, zzmn, zznt {
    private static final long[] zza = null;
    private static final zzna zzb = null;
    private long[] zzc;
    private int zzd;

    static {
        long[] r3 = new long[0];
        zza = r3;
        zzb = new zzna(r3, 0, false);
    }

    zzna() {
        this(zza, 0, true);
    }

    public static zzna zze() {
        return zzb;
    }

    private static int zzi(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final void zzj(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzk(r3));
    }

    private final String zzk(int r5) {
        return zzkw.zza(this.zzd, r5, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r3 = ((Long) r7).longValue();
        zzcF();
        if (r6 < 0) goto L13;
        int r8 = this.zzd;
        if (r6 > r8) goto L13;
        int r4 = r6 + 1;
        long[] r5 = this.zzc;
        int r9 = r5.length;
        if (r8 >= r9) goto L9;
        System.arraycopy(r5, r6, r5, r4, r8 - r6);
    L10:
        this.zzc[r6] = r3;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r10 = new long[zzi(r9)];
        System.arraycopy(this.zzc, 0, r10, 0, r6);
        System.arraycopy(this.zzc, r6, r10, r4, this.zzd - r6);
        this.zzc = r10;
    L13:
        throw new IndexOutOfBoundsException(zzk(r6));
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzcF();
        byte[] r3 = zzmp.zzb;
        r6.getClass();
        if ((r6 instanceof zzna) == false) goto L5;
        zzna r7 = (zzna) r6;
        int r4 = r7.zzd;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.zzd;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        long[] r9 = this.zzc;
        if (r8 <= r9.length) goto L14;
        this.zzc = Arrays.copyOf(r9, r8);
    L14:
        System.arraycopy(r7.zzc, 0, this.zzc, this.zzd, r7.zzd);
        this.zzd = r8;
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
        if ((r9 instanceof zzna) == false) goto L8;
        zzna r10 = (zzna) r9;
        if (this.zzd == r10.zzd) goto L12;
        return false;
    L12:
        long[] r11 = r10.zzc;
        int r3 = 0;
    L14:
        if (r3 >= this.zzd) goto L19;
        if (this.zzc[r3] != r11[r3]) goto L17;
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
        return Long.valueOf(this.zzc[r4]);
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzd) goto L6;
        long r5 = this.zzc[r3];
        byte[] r6 = zzmp.zzb;
        r4 = (r4 * 31) + ((int) (r5 ^ (r5 >>> 32)));
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r3 = ((Long) r8).longValue();
        int r9 = this.zzd;
        int r4 = 0;
    L6:
        if (r4 >= r9) goto L11;
        if (this.zzc[r4] == r3) goto L9;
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
        long[] r3 = this.zzc;
        long r4 = r3[r6];
        int r5 = this.zzd;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zzcF();
        if (r4 < r3) goto L7;
        long[] r5 = this.zzc;
        System.arraycopy(r5, r4, r5, r3, this.zzd - r4);
        this.zzd -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        long r3 = ((Long) r6).longValue();
        zzcF();
        zzj(r5);
        long[] r7 = this.zzc;
        long r4 = r7[r5];
        r7[r5] = r3;
        return Long.valueOf(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final long zzc(int r4) {
        zzj(r4);
        return this.zzc[r4];
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    public final zzmn zzd(int r4) {
        if (r4 < this.zzd) goto L10;
        if (r4 != 0) goto L6;
        long[] r5 = zza;
    L8:
        return new zzna(r5, this.zzd, true);
    L6:
        r5 = Arrays.copyOf(this.zzc, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final void zzf(long r5) {
        zzcF();
        int r3 = this.zzd;
        int r4 = this.zzc.length;
        if (r3 != r4) goto L5;
        long[] r6 = new long[zzi(r4)];
        System.arraycopy(this.zzc, 0, r6, 0, this.zzd);
        this.zzc = r6;
    L5:
        long[] r7 = this.zzc;
        int r8 = this.zzd;
        this.zzd = r8 + 1;
        r7[r8] = r5;
    }

    @Override // com.google.android.gms.internal.measurement.zzmo, com.google.android.gms.internal.measurement.zzmh
    public final /* bridge */ /* synthetic */ zzmo zzg(int r3) {
        return zzd(r3);
    }

    final void zzh(int r3) {
        int r4 = this.zzc.length;
        if (r3 > r4) goto L5;
        return;
    L5:
        if (r4 == 0) goto L10;
    L6:
        if (r4 >= r3) goto L8;
        r4 = zzi(r4);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r4);
        return;
    L10:
        this.zzc = new long[Math.max(r3, 10)];
    }

    private zzna(long[] r3, int r4, boolean r5) {
        super(r5);
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzf(((Long) r3).longValue());
        return true;
    }
}
