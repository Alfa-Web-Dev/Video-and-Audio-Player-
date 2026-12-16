package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
final class zze {
    private final zzji zza;

    zze(zzji r3) {
        this.zza = r3;
    }

    static zze zzc(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L8:
        zzji r4 = zzji.zza;
    L10:
        return new zze(r4);
    L5:
        if (r3.length() > 1) goto L8;
        r4 = zzjl.zzj(r3.charAt(0));
        goto L10
    }

    final zzji zza() {
        return this.zza;
    }

    final String zzb() {
        return String.valueOf(zzjl.zzm(this.zza));
    }
}
