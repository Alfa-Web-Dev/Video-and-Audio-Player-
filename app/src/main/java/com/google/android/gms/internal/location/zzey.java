package com.google.android.gms.internal.location;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzey extends zzex {
    static final zzex zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzey(new Object[0], 0);
    }

    zzey(Object[] r3, int r4) {
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzer.zzc(r3, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        Object r4 = this.zzb[r3];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.location.zzex, com.google.android.gms.internal.location.zzeu
    final int zzg(Object[] r3, int r4) {
        System.arraycopy(this.zzb, 0, r3, 0, this.zzc);
        return this.zzc;
    }
}
