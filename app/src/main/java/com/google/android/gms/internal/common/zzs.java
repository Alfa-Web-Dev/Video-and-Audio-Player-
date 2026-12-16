package com.google.android.gms.internal.common;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzv {
    final /* synthetic */ zzp zza;

    zzs(zzw r3, CharSequence r4, zzp r5) {
        this.zza = r5;
        super(r3, r4);
    }

    @Override // com.google.android.gms.internal.common.zzv
    final int zzc(int r5) {
        CharSequence r3 = this.zzb;
        int r4 = r3.length();
        zzr.zzc(r5, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    L3:
        if (r5 >= r4) goto L8;
        if (this.zza.zza(r3.charAt(r5)) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzv
    final int zzd(int r3) {
        return r3 + 1;
    }
}
