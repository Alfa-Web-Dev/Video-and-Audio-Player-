package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzdz extends zzdw {
    static final zzdz zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r3 = new Object[0];
        zzd = r3;
        zza = new zzdz(r3, 0, r3, 0, 0);
    }

    zzdz(Object[] r3, int r4, Object[] r5, int r6, int r7) {
        this.zzb = r3;
        this.zze = r4;
        this.zzc = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r5) {
        if (r5 == null) goto L16;
        Object[] r3 = this.zzc;
        if (r3.length == 0) goto L16;
        int r4 = zzdr.zza(r5.hashCode());
    L8:
        int r6 = r4 & this.zzf;
        Object r7 = r3[r6];
        if (r7 == null) goto L10;
        if (r7.equals(r5) == true) goto L13;
        r4 = r6 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    L16:
        return false;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdw, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdw, com.google.android.gms.internal.consent_sdk.zzds, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzg().zzh(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final int zza(Object[] r3, int r4) {
        Object[] r5 = this.zzb;
        int r6 = this.zzg;
        System.arraycopy(r5, 0, r3, 0, r6);
        return r6;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdw, com.google.android.gms.internal.consent_sdk.zzds
    public final zzeb zzd() {
        return zzg().zzh(0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final Object[] zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdw
    final zzdv zzh() {
        return zzdv.zzg(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdw
    final boolean zzl() {
        return true;
    }
}
