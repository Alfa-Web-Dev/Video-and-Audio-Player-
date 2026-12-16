package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzpd extends zzpb implements RandomAccess, zzqr {
    private static final boolean[] zza = null;
    private boolean[] zzb;
    private int zzc;

    static {
        boolean[] r3 = new boolean[0];
        zza = r3;
        new zzpd(r3, 0, false);
    }

    zzpd() {
        this(zza, 0, true);
    }

    private static int zzf(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private final String zzg(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzg(r3));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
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
        boolean[] r10 = new boolean[zzf(r9)];
        System.arraycopy(this.zzb, 0, r10, 0, r5);
        System.arraycopy(this.zzb, r5, r10, r4, this.zzc - r5);
        this.zzb = r10;
    L13:
        throw new IndexOutOfBoundsException(zzg(r5));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzqs.zzb;
        r6.getClass();
        if ((r6 instanceof zzpd) == false) goto L5;
        zzpd r7 = (zzpd) r6;
        int r4 = r7.zzc;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.zzc;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        boolean[] r9 = this.zzb;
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

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzpd) == false) goto L8;
        zzpd r7 = (zzpd) r6;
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
        zzh(r3);
        return Boolean.valueOf(this.zzb[r3]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        r4 = (r4 * 31) + zzqs.zza(this.zzb[r3]);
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

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r5) {
        zza();
        zzh(r5);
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

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        boolean r5 = ((Boolean) r4).booleanValue();
        zza();
        zzh(r3);
        boolean[] r6 = this.zzb;
        boolean r7 = r6[r3];
        r6[r3] = r5;
        return Boolean.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    public final /* bridge */ /* synthetic */ zzqr zzd(int r4) {
        if (r4 < this.zzc) goto L10;
        if (r4 != 0) goto L6;
        boolean[] r5 = zza;
    L8:
        return new zzpd(r5, this.zzc, true);
    L6:
        r5 = Arrays.copyOf(this.zzb, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final boolean zze(int r3) {
        zzh(r3);
        return this.zzb[r3];
    }

    private zzpd(boolean[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r5) {
        boolean r6 = ((Boolean) r5).booleanValue();
        zza();
        int r3 = this.zzc;
        int r4 = this.zzb.length;
        if (r3 != r4) goto L5;
        boolean[] r7 = new boolean[zzf(r4)];
        System.arraycopy(this.zzb, 0, r7, 0, this.zzc);
        this.zzb = r7;
    L5:
        boolean[] r8 = this.zzb;
        int r9 = this.zzc;
        this.zzc = r9 + 1;
        r8[r9] = r6;
        return true;
    }
}
