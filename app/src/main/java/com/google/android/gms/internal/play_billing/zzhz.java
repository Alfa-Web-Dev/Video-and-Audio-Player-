package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzhz extends zzfb implements RandomAccess {
    private static final Object[] zza = null;
    private static final zzhz zzb = null;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] r3 = new Object[0];
        zza = r3;
        zzb = new zzhz(r3, 0, false);
    }

    zzhz() {
        this(zza, 0, true);
    }

    public static zzhz zze() {
        return zzb;
    }

    private static int zzg(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final String zzh(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzd;
    }

    private final void zzi(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzd) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzh(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zza();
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
        Object[] r9 = new Object[zzg(r8)];
        System.arraycopy(this.zzc, 0, r9, 0, r5);
        System.arraycopy(this.zzc, r5, r9, r4, this.zzd - r5);
        this.zzc = r9;
    L13:
        throw new IndexOutOfBoundsException(zzh(r5));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r3 = (List) r7;
        int r4 = this.zzd;
        if (r4 == r3.size()) goto L16;
        return false;
    L16:
        if ((r7 instanceof zzhz) == false) goto L24;
        zzhz r8 = (zzhz) r7;
        int r5 = 0;
    L18:
        if (r5 >= r4) goto L23;
        if (this.zzc[r5].equals(r8.zzc[r5]) == false) goto L21;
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
        if (this.zzc[r9].equals(r3.get(r9)) == false) goto L28;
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
    public final Object get(int r3) {
        zzi(r3);
        return this.zzc[r3];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = this.zzd;
        int r4 = 0;
        int r5 = 1;
    L3:
        if (r4 >= r3) goto L5;
        r5 = (r5 * 31) + this.zzc[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zza();
        zzi(r5);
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

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zza();
        zzi(r3);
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

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final /* bridge */ /* synthetic */ zzgu zzd(int r4) {
        if (r4 < this.zzd) goto L10;
        if (r4 != 0) goto L6;
        Object[] r5 = zza;
    L8:
        return new zzhz(r5, this.zzd, true);
    L6:
        r5 = Arrays.copyOf(this.zzc, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    final void zzf(int r3) {
        int r4 = this.zzc.length;
        if (r3 > r4) goto L5;
        return;
    L5:
        if (r4 == 0) goto L10;
    L6:
        if (r4 >= r3) goto L8;
        r4 = zzg(r4);
        goto L6
    L8:
        this.zzc = Arrays.copyOf(this.zzc, r4);
        return;
    L10:
        this.zzc = new Object[Math.max(r3, 10)];
    }

    private zzhz(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r4) {
        zza();
        int r3 = this.zzd;
        int r5 = this.zzc.length;
        if (r3 != r5) goto L5;
        this.zzc = Arrays.copyOf(this.zzc, zzg(r5));
    L5:
        Object[] r6 = this.zzc;
        int r7 = this.zzd;
        this.zzd = r7 + 1;
        r6[r7] = r4;
        ((AbstractList) this).modCount++;
        return true;
    }
}
