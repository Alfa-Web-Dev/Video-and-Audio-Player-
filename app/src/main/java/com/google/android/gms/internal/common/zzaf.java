package com.google.android.gms.internal.common;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzaf extends zzah {
    private final transient zzah zza;

    zzaf(zzah r3) {
        this.zza = r3;
    }

    private final int zzs(int r3) {
        return (this.zza.size() - 1) - r3;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r3) {
        return this.zza.contains(r3);
    }

    @Override // java.util.List
    public final Object get(int r4) {
        zzah r3 = this.zza;
        zzr.zzb(r4, r3.size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return r3.get(zzs(r4));
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int indexOf(Object r3) {
        int r4 = this.zza.lastIndexOf(r3);
        if (r4 >= 0) goto L5;
        return -1;
    L5:
        return zzs(r4);
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int lastIndexOf(Object r3) {
        int r4 = this.zza.indexOf(r3);
        if (r4 >= 0) goto L5;
        return -1;
    L5:
        return zzs(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzi(r3, r4);
    }

    @Override // com.google.android.gms.internal.common.zzac
    final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzi(int r3, int r4) {
        zzah r5 = this.zza;
        zzr.zzd(r3, r4, r5.size());
        return r5.zzi(r5.size() - r4, r5.size() - r3).zzh();
    }
}
