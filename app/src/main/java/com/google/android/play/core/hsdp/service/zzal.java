package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzal extends com.google.android.play.core.hsdp.protocol.zzk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzan f34379a;

    /* synthetic */ zzal(zzan r3, zzam r4) {
        Objects.requireNonNull(r3);
        this.f34379a = r3;
    }

    abstract void N(int r3, String r4);

    @Override // com.google.android.play.core.hsdp.protocol.zzl
    public final void a(Bundle r5) {
        zzbd.a(zzan.f(this.f34379a), r5);
        int r3 = r5.getInt("hsdpPrewarmStatusCode", 1);
        if (r5.containsKey("hsdpPrewarmStatusCode") == true) goto L6;
        Log.w("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: cannot find status code");
    L6:
        if (Log.isLoggable("HsdpClientImpl", 3) == false) goto L8;
        Log.d("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: " + r3);
    L8:
        String r6 = r5.getString("errorMessage", "");
        if (r3 != 2) goto L11;
        return;
    L11:
        if (r3 == 6) goto L14;
        N(r3, r6);
        return;
    L14:
        zzd();
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzl
    public final void zzb(Bundle r3) {
        this.f34379a.e();
    }

    abstract void zzd();
}
