package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzqn extends zzpb implements RandomAccess, zzqq {
    private static final int[] zza = null;
    private static final zzqn zzb = null;
    private int[] zzc;
    private int zzd;

    static {
        int[] r3 = new int[0];
        zza = r3;
        zzb = new zzqn(r3, 0, false);
    }

    zzqn() {
        this(zza, 0, true);
    }

    public static zzqn zzf() {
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

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r5, Object r6) {
        int r7 = ((Integer) r6).intValue();
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.zzd;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        int[] r8 = this.zzc;
        int r9 = r8.length;
        if (r3 >= r9) goto L9;
        System.arraycopy(r8, r5, r8, r4, r3 - r5);
    L10:
        this.zzc[r5] = r7;
        this.zzd++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r10 = new int[zzg(r9)];
        System.arraycopy(this.zzc, 0, r10, 0, r5);
        System.arraycopy(this.zzc, r5, r10, r4, this.zzd - r5);
        this.zzc = r10;
    L13:
        throw new IndexOutOfBoundsException(zzh(r5));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzqs.zzb;
        r6.getClass();
        if ((r6 instanceof zzqn) == false) goto L5;
        zzqn r7 = (zzqn) r6;
        int r4 = r7.zzd;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.zzd;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        int[] r9 = this.zzc;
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

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzqn) == false) goto L8;
        zzqn r7 = (zzqn) r6;
        if (this.zzd == r7.zzd) goto L12;
        return false;
    L12:
        int[] r8 = r7.zzc;
        int r3 = 0;
    L14:
        if (r3 >= this.zzd) goto L19;
        if (this.zzc[r3] != r8[r3]) goto L17;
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
        return Integer.valueOf(this.zzc[r3]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzd) goto L6;
        r4 = (r4 * 31) + this.zzc[r3];
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r6 = ((Integer) r5).intValue();
        int r3 = this.zzd;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.zzc[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r5) {
        zza();
        zzi(r5);
        int[] r3 = this.zzc;
        int r4 = r3[r5];
        int r6 = this.zzd;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        int[] r5 = this.zzc;
        System.arraycopy(r5, r4, r5, r3, this.zzd - r4);
        this.zzd -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        int r5 = ((Integer) r4).intValue();
        zza();
        zzi(r3);
        int[] r6 = this.zzc;
        int r7 = r6[r3];
        r6[r3] = r5;
        return Integer.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    public final /* bridge */ /* synthetic */ zzqr zzd(int r4) {
        if (r4 < this.zzd) goto L10;
        if (r4 != 0) goto L6;
        int[] r5 = zza;
    L8:
        return new zzqn(r5, this.zzd, true);
    L6:
        r5 = Arrays.copyOf(this.zzc, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final int zze(int r3) {
        zzi(r3);
        return this.zzc[r3];
    }

    private zzqn(int[] r3, int r4, boolean r5) {
        super(r5);
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r5) {
        int r6 = ((Integer) r5).intValue();
        zza();
        int r3 = this.zzd;
        int r4 = this.zzc.length;
        if (r3 != r4) goto L5;
        int[] r7 = new int[zzg(r4)];
        System.arraycopy(this.zzc, 0, r7, 0, this.zzd);
        this.zzc = r7;
    L5:
        int[] r8 = this.zzc;
        int r9 = this.zzd;
        this.zzd = r9 + 1;
        r8[r9] = r6;
        return true;
    }
}
