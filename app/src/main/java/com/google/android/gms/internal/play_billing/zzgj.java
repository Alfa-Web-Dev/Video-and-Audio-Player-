package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzgj extends zzfb implements RandomAccess, zzgu {
    private static final float[] zza = null;
    private float[] zzb;
    private int zzc;

    static {
        float[] r3 = new float[0];
        zza = r3;
        new zzgj(r3, 0, false);
    }

    zzgj() {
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
    public final /* synthetic */ void add(int r5, Object r6) {
        float r7 = ((Float) r6).floatValue();
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.zzc;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        float[] r8 = this.zzb;
        int r9 = r8.length;
        if (r3 >= r9) goto L9;
        System.arraycopy(r8, r5, r8, r4, r3 - r5);
    L10:
        this.zzb[r5] = r7;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r10 = new float[zzh(r9)];
        System.arraycopy(this.zzb, 0, r10, 0, r5);
        System.arraycopy(this.zzb, r5, r10, r4, this.zzc - r5);
        this.zzb = r10;
    L13:
        throw new IndexOutOfBoundsException(zzi(r5));
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        r6.getClass();
        if ((r6 instanceof zzgj) == false) goto L5;
        zzgj r7 = (zzgj) r6;
        int r3 = r7.zzc;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.zzc;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        float[] r8 = this.zzb;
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
        if ((r6 instanceof zzgj) == false) goto L8;
        zzgj r7 = (zzgj) r6;
        if (this.zzc == r7.zzc) goto L12;
        return false;
    L12:
        float[] r8 = r7.zzb;
        int r3 = 0;
    L14:
        if (r3 >= this.zzc) goto L19;
        if (Float.floatToIntBits(this.zzb[r3]) != Float.floatToIntBits(r8[r3])) goto L17;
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
        zzj(r3);
        return Float.valueOf(this.zzb[r3]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.zzc) goto L6;
        r4 = (r4 * 31) + Float.floatToIntBits(this.zzb[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Float) == true) goto L5;
        return -1;
    L5:
        float r6 = ((Float) r5).floatValue();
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
        zzj(r5);
        float[] r3 = this.zzb;
        float r4 = r3[r5];
        int r6 = this.zzc;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        float[] r5 = this.zzb;
        System.arraycopy(r5, r4, r5, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        float r5 = ((Float) r4).floatValue();
        zza();
        zzj(r3);
        float[] r6 = this.zzb;
        float r7 = r6[r3];
        r6[r3] = r5;
        return Float.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final /* bridge */ /* synthetic */ zzgu zzd(int r4) {
        if (r4 < this.zzc) goto L10;
        if (r4 != 0) goto L6;
        float[] r5 = zza;
    L8:
        return new zzgj(r5, this.zzc, true);
    L6:
        r5 = Arrays.copyOf(this.zzb, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    public final float zze(int r3) {
        zzj(r3);
        return this.zzb[r3];
    }

    public final void zzf(float r5) {
        zza();
        int r3 = this.zzc;
        int r4 = this.zzb.length;
        if (r3 != r4) goto L5;
        float[] r6 = new float[zzh(r4)];
        System.arraycopy(this.zzb, 0, r6, 0, this.zzc);
        this.zzb = r6;
    L5:
        float[] r7 = this.zzb;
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
        this.zzb = new float[Math.max(r3, 10)];
    }

    private zzgj(float[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzf(((Float) r3).floatValue());
        return true;
    }
}
