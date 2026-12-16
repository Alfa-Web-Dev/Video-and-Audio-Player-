package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzff extends zzfb implements RandomAccess, zzgu {
    private static final boolean[] zza = null;
    private boolean[] zzb;
    private int zzc;

    static {
        boolean[] r3 = new boolean[0];
        zza = r3;
        new zzff(r3, 0, false);
    }

    zzff() {
        this(zza, 0, true);
    }

    private static int zzg(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final String zzh(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzi(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzh(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r5, Object r6) {
        boolean r7 = ((Boolean) r6).booleanValue();
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.zzc;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        boolean[] r8 = this.zzb;
        int r9 = r8.length;
        if (r3 >= r9) goto L9;
        System.arraycopy(r8, r5, r8, r4, r3 - r5);
    L10:
        this.zzb[r5] = r7;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        boolean[] r10 = new boolean[zzg(r9)];
        System.arraycopy(this.zzb, 0, r10, 0, r5);
        System.arraycopy(this.zzb, r5, r10, r4, this.zzc - r5);
        this.zzb = r10;
    L13:
        throw new IndexOutOfBoundsException(zzh(r5));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        r6.getClass();
        if ((r6 instanceof zzff) == false) goto L5;
        zzff r7 = (zzff) r6;
        int r3 = r7.zzc;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.zzc;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        boolean[] r8 = this.zzb;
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
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzff) == false) goto L8;
        zzff r7 = (zzff) r6;
        if (this.zzc == r7.zzc) goto L12;
        return false;
    L12:
        boolean[] r8 = r7.zzb;
        int r3 = 0;
    L14:
        if (r3 >= this.zzc) goto L19;
        if (this.zzb[r3] != r8[r3]) goto L17;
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
    public final /* synthetic */ Object get(int r3) {
        zzi(r3);
        return Boolean.valueOf(this.zzb[r3]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        r4 = (r4 * 31) + zzgv.zza(this.zzb[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Boolean) == true) goto L5;
        return -1;
    L5:
        boolean r6 = ((Boolean) r5).booleanValue();
        int r3 = this.zzc;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.zzb[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r5) {
        zza();
        zzi(r5);
        boolean[] r3 = this.zzb;
        boolean r4 = r3[r5];
        int r6 = this.zzc;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        boolean[] r5 = this.zzb;
        System.arraycopy(r5, r4, r5, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        boolean r5 = ((Boolean) r4).booleanValue();
        zza();
        zzi(r3);
        boolean[] r6 = this.zzb;
        boolean r7 = r6[r3];
        r6[r3] = r5;
        return Boolean.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final /* bridge */ /* synthetic */ zzgu zzd(int r4) {
        if (r4 < this.zzc) goto L10;
        if (r4 != 0) goto L6;
        boolean[] r5 = zza;
    L8:
        return new zzff(r5, this.zzc, true);
    L6:
        r5 = Arrays.copyOf(this.zzb, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final void zze(boolean r5) {
        zza();
        int r3 = this.zzc;
        int r4 = this.zzb.length;
        if (r3 != r4) goto L5;
        boolean[] r6 = new boolean[zzg(r4)];
        System.arraycopy(this.zzb, 0, r6, 0, this.zzc);
        this.zzb = r6;
    L5:
        boolean[] r7 = this.zzb;
        int r8 = this.zzc;
        this.zzc = r8 + 1;
        r7[r8] = r5;
    }

    public final boolean zzf(int r3) {
        zzi(r3);
        return this.zzb[r3];
    }

    private zzff(boolean[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zze(((Boolean) r3).booleanValue());
        return true;
    }
}
