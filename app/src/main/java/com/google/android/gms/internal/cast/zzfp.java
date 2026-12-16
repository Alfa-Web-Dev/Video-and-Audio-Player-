package com.google.android.gms.internal.cast;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzfp extends zzfh {
    final /* synthetic */ zzfq zza;

    zzfp(zzfq r3) {
        this.zza = r3;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        zzeu.zza(r3, zzfq.zzm(this.zza), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        zzfq r4 = this.zza;
        int r5 = r3 + r3;
        Object r6 = zzfq.zzn(r4)[r5];
        r6.getClass();
        Object r7 = zzfq.zzn(r4)[r5 + 1];
        r7.getClass();
        return new AbstractMap.SimpleImmutableEntry(r6, r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzfq.zzm(this.zza);
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    public final boolean zzf() {
        return true;
    }
}
