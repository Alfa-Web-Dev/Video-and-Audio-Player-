package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzte extends zzra implements RandomAccess, zzso, zztw {
    private static final zzte zza = null;
    private long[] zzb;
    private int zzc;

    static {
        zza = new zzte(new long[0], 0, false);
    }

    zzte() {
        this(new long[10], 0, true);
    }

    public static zzte zze() {
        return zza;
    }

    private final String zzf(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzf(r3));
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r3 = ((Long) r7).longValue();
        zza();
        if (r6 < 0) goto L13;
        int r8 = this.zzc;
        if (r6 > r8) goto L13;
        long[] r4 = this.zzb;
        if (r8 >= r4.length) goto L9;
        System.arraycopy(r4, r6, r4, r6 + 1, r8 - r6);
    L10:
        this.zzb[r6] = r3;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r9 = new long[((r8 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r9, 0, r6);
        System.arraycopy(this.zzb, r6, r9, r6 + 1, this.zzc - r6);
        this.zzb = r9;
    L13:
        throw new IndexOutOfBoundsException(zzf(r6));
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzsq.zzd;
        r6.getClass();
        if ((r6 instanceof zzte) == false) goto L5;
        zzte r7 = (zzte) r6;
        int r4 = r7.zzc;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.zzc;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        long[] r9 = this.zzb;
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

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzte) == false) goto L8;
        zzte r10 = (zzte) r9;
        if (this.zzc == r10.zzc) goto L12;
        return false;
    L12:
        long[] r11 = r10.zzb;
        int r3 = 0;
    L14:
        if (r3 >= this.zzc) goto L19;
        if (this.zzb[r3] != r11[r3]) goto L17;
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
        zzh(r4);
        return Long.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        long r5 = this.zzb[r3];
        byte[] r6 = zzsq.zzd;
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

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzh(r6);
        long[] r3 = this.zzb;
        long r4 = r3[r6];
        int r5 = this.zzc;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        long[] r5 = this.zzb;
        System.arraycopy(r5, r4, r5, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        long r3 = ((Long) r6).longValue();
        zza();
        zzh(r5);
        long[] r7 = this.zzb;
        long r4 = r7[r5];
        r7[r5] = r3;
        return Long.valueOf(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    public final long zzd(int r4) {
        zzh(r4);
        return this.zzb[r4];
    }

    @Override // com.google.android.gms.internal.cast.zzsp
    public final /* bridge */ /* synthetic */ zzsp zzg(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzte(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    private zzte(long[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.cast.zzra, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r7) {
        long r3 = ((Long) r7).longValue();
        zza();
        int r8 = this.zzc;
        long[] r4 = this.zzb;
        if (r8 != r4.length) goto L5;
        long[] r5 = new long[((r8 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r5, 0, r8);
        this.zzb = r5;
    L5:
        long[] r9 = this.zzb;
        int r6 = this.zzc;
        this.zzc = r6 + 1;
        r9[r6] = r3;
        return true;
    }
}
