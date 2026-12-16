package com.google.android.gms.internal.cast;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes3.dex */
final class zzfo extends zzfh {
    static final zzfh zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzfo(new Object[0], 0);
    }

    zzfo(Object[] r3, int r4) {
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzeu.zza(r3, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        Object r4 = this.zzb[r3];
        r4.getClass();
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzfh, com.google.android.gms.internal.cast.zzfd
    final int zza(Object[] r3, int r4) {
        System.arraycopy(this.zzb, 0, r3, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final Object[] zzg() {
        return this.zzb;
    }
}
