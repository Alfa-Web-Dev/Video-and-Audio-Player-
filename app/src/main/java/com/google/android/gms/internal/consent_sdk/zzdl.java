package com.google.android.gms.internal.consent_sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes3.dex */
final class zzdl extends zzdn {
    zzdl(zzdo r3, CharSequence r4, zzdh r5) {
        super(r3, r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdn
    final int zzc(int r3) {
        return r3 + 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdn
    final int zzd(int r5) {
        CharSequence r3 = this.zza;
        int r4 = r3.length();
        zzdj.zzb(r5, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    L3:
        if (r5 >= r4) goto L8;
        if (r3.charAt(r5) == ',') goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }
}
