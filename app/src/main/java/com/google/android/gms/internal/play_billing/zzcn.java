package com.google.android.gms.internal.play_billing;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzcn extends zzca {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzcn(Object[] r3, int r4, int r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzbl.zza(r3, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        Object r4 = this.zza[(r3 + r3) + this.zzb];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final boolean zzf() {
        return true;
    }
}
