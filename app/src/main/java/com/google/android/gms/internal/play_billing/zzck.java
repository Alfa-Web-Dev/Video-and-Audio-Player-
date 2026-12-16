package com.google.android.gms.internal.play_billing;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzck extends zzca {
    final /* synthetic */ zzcl zza;

    zzck(zzcl r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r4) {
        zzcl r3 = this.zza;
        zzbl.zza(r4, zzcl.zzm(r3), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        int r5 = r4 + r4;
        Object r6 = zzcl.zzn(r3)[r5];
        Objects.requireNonNull(r6);
        Object r7 = zzcl.zzn(r3)[r5 + 1];
        Objects.requireNonNull(r7);
        return new AbstractMap.SimpleImmutableEntry(r6, r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzcl.zzm(this.zza);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final boolean zzf() {
        return true;
    }
}
