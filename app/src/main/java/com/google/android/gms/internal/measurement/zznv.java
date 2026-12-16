package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zznv extends zzku implements RandomAccess {
    private static final Object[] zza = null;
    private static final zznv zzb = null;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] r3 = new Object[0];
        zza = r3;
        zzb = new zznv(r3, 0, false);
    }

    zznv() {
        this(zza, 0, true);
    }

    public static zznv zzd() {
        return zzb;
    }

    private static int zzf(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzi(r3));
    }

    private final String zzi(int r5) {
        return zzkw.zza(this.zzd, r5, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zzcF();
        if (r5 < 0) goto L13;
        int r3 = this.zzd;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        Object[] r7 = this.zzc;
        int r8 = r7.length;
        if (r3 >= r8) goto L9;
        System.arraycopy(r7, r5, r7, r4, r3 - r5);
    L10:
        this.zzc[r5] = r6;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r9 = new Object[zzf(r8)];
        System.arraycopy(this.zzc, 0, r9, 0, r5);
        System.arraycopy(this.zzc, r5, r9, r4, this.zzd - r5);
        this.zzc = r9;
    L13:
        throw new IndexOutOfBoundsException(zzi(r5));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        zzh(r3);
        return this.zzc[r3];
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zzcF();
        zzh(r5);
        Object[] r3 = this.zzc;
        Object r4 = r3[r5];
        int r6 = this.zzd;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zzcF();
        zzh(r3);
        Object[] r5 = this.zzc;
        Object r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    final void zze(int r3) {
        int r4 = this.zzc.length;
        if (r3 > r4) goto L5;
        return;
    L5:
        if (r4 == 0) goto L10;
    L6:
        if (r4 >= r3) goto L8;
        r4 = zzf(r4);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r4);
        return;
    L10:
        this.zzc = new Object[Math.max(r3, 10)];
    }

    @Override // com.google.android.gms.internal.measurement.zzmo, com.google.android.gms.internal.measurement.zzmh
    public final /* bridge */ /* synthetic */ zzmo zzg(int r4) {
        if (r4 < this.zzd) goto L10;
        if (r4 != 0) goto L6;
        Object[] r5 = zza;
    L8:
        return new zznv(r5, this.zzd, true);
    L6:
        r5 = Arrays.copyOf(this.zzc, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    private zznv(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzku, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r4) {
        zzcF();
        int r3 = this.zzd;
        int r5 = this.zzc.length;
        if (r3 != r5) goto L5;
        this.zzc = Arrays.copyOf(this.zzc, zzf(r5));
    L5:
        Object[] r6 = this.zzc;
        int r7 = this.zzd;
        this.zzd = r7 + 1;
        r6[r7] = r4;
        ((AbstractList) this).modCount++;
        return true;
    }
}
