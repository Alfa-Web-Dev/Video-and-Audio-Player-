package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzn extends com.google.android.play.core.hsdp.protocol.zzd {
    /* synthetic */ zzn(zzo r3) {
    }

    abstract void N(int r3);

    abstract void O();

    abstract void P();

    abstract void Q();

    @Override // com.google.android.play.core.hsdp.protocol.zze
    public final void zzb(Bundle r3) {
        int r4 = r3.getInt("statusCode", 9270);
        if (r4 != 9281) goto L5;
        Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
        return;
    L5:
        if (r4 == 9282) goto L23;
        switch(r4) {
            case 9271: goto L21;
            case 9272: goto L19;
            case 9273: goto L17;
            case 9274: goto L15;
            case 9275: goto L13;
            case 9276: goto L11;
            case 9277: goto L9;
            default: goto L7;
        };
    L7:
        N(r4);
        return;
    L9:
        zzg();
        return;
    L11:
        zze();
        return;
    L13:
        Q();
        return;
    L15:
        zzc();
        return;
    L17:
        P();
        return;
    L19:
        zzh();
        return;
    L21:
        O();
        return;
    L23:
        zzd();
    }

    abstract void zzc();

    abstract void zzd();

    abstract void zze();

    abstract void zzg();

    abstract void zzh();
}
