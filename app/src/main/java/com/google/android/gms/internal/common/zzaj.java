package com.google.android.gms.internal.common;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzaj extends zzah {
    static final zzah zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzaj(new Object[0], 0);
    }

    zzaj(Object[] r3, int r4) {
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzr.zzb(r3, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        Object r4 = this.zzb[r3];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzah, com.google.android.gms.internal.common.zzac
    final int zzg(Object[] r3, int r4) {
        Object[] r5 = this.zzb;
        int r6 = this.zzc;
        System.arraycopy(r5, 0, r3, 0, r6);
        return r6;
    }
}
