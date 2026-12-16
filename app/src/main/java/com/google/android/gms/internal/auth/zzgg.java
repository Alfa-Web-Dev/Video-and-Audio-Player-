package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzgg extends zzdr implements RandomAccess {
    private static final zzgg zza = null;
    private Object[] zzb;
    private int zzc;

    static {
        zza = new zzgg(new Object[0], 0, false);
    }

    zzgg() {
        this(new Object[10], 0, true);
    }

    public static zzgg zze() {
        return zza;
    }

    private final String zzf(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzg(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzf(r3));
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.zzc;
        if (r5 > r3) goto L13;
        Object[] r4 = this.zzb;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.zzb[r5] = r6;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r7 = new Object[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r7, 0, r5);
        System.arraycopy(this.zzb, r5, r7, r5 + 1, this.zzc - r5);
        this.zzb = r7;
    L13:
        throw new IndexOutOfBoundsException(zzf(r5));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        zzg(r3);
        return this.zzb[r3];
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zza();
        zzg(r5);
        Object[] r3 = this.zzb;
        Object r4 = r3[r5];
        int r6 = this.zzc;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zza();
        zzg(r3);
        Object[] r5 = this.zzb;
        Object r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzez
    public final /* bridge */ /* synthetic */ zzez zzd(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzgg(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    private zzgg(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.auth.zzdr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r5) {
        zza();
        int r3 = this.zzc;
        Object[] r4 = this.zzb;
        if (r3 != r4.length) goto L5;
        this.zzb = Arrays.copyOf(r4, ((r3 * 3) / 2) + 1);
    L5:
        Object[] r6 = this.zzb;
        int r7 = this.zzc;
        this.zzc = r7 + 1;
        r6[r7] = r5;
        ((AbstractList) this).modCount++;
        return true;
    }
}
