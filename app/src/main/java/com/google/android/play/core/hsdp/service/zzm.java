package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzm extends com.google.android.play.core.hsdp.protocol.zzd {
    @Override // com.google.android.play.core.hsdp.protocol.zze
    public final void zzb(Bundle r3) {
        int r4 = r3.getInt("statusCode", 9270);
        if (r4 != 9272) goto L5;
        zzd();
        return;
    L5:
        if (r4 == 9281) goto L8;
        zzc(r4);
        return;
    L8:
        Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
    }

    abstract void zzc(int r3);

    abstract void zzd();
}
