package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzcp extends zzcf {
    static final zzcp zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r3 = new Object[0];
        zzd = r3;
        zza = new zzcp(r3, 0, r3, 0, 0);
    }

    zzcp(Object[] r3, int r4, Object[] r5, int r6, int r7) {
        this.zzb = r3;
        this.zze = r4;
        this.zzc = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r5) {
        if (r5 == null) goto L15;
        Object[] r3 = this.zzc;
        if (r3.length == 0) goto L15;
        int r4 = zzbu.zza(r5.hashCode());
    L7:
        int r6 = r4 & this.zzf;
        Object r7 = r3[r6];
        if (r7 == null) goto L9;
        if (r7.equals(r5) == true) goto L12;
        r4 = r6 + 1;
        goto L7
    L12:
        return true;
    L9:
        return false;
    L15:
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf, com.google.android.gms.internal.play_billing.zzbx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzn(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zza(Object[] r3, int r4) {
        Object[] r5 = this.zzb;
        int r6 = this.zzg;
        System.arraycopy(r5, 0, r3, 0, r6);
        return r6;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf, com.google.android.gms.internal.play_billing.zzbx
    public final zzcs zze() {
        return zzd().zzn(0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final Object[] zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf
    final zzca zzi() {
        return zzca.zzi(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf
    final boolean zzl() {
        return true;
    }
}
