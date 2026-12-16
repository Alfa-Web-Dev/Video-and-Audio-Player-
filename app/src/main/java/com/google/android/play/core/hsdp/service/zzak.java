package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzak extends com.google.android.play.core.hsdp.protocol.zzi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzan f34378a;

    /* synthetic */ zzak(zzan r3, zzam r4) {
        Objects.requireNonNull(r3);
        this.f34378a = r3;
    }

    abstract void N(String r3);

    abstract void O(String r3, int r4, String r5);

    abstract void P(String r3);

    abstract void Q(String r3);

    @Override // com.google.android.play.core.hsdp.protocol.zzj
    public final void a(Bundle r7) {
        zzbd.a(zzan.f(this.f34378a), r7);
        int r3 = r7.getInt("hsdpStatusCode", 1);
        if (r7.containsKey("hsdpStatusCode") == true) goto L5;
        Log.w("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find status code");
    L5:
        String r4 = r7.getString("targetPackage", "");
        if (Log.isLoggable("HsdpClientImpl", 4) == false) goto L9;
        Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + r3 + " for target package: " + r4);
    L9:
        if (r4.isEmpty() == false) goto L13;
        Log.e("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
        return;
    L13:
        switch(r3) {
            case 1: goto L28;
            case 2: goto L30;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            default: goto L14;
        };
    L14:
        Log.w("HsdpClientImpl", "Ignoring HSDP service unsupported status code: " + r3 + " for target package: " + r4);
        return;
    L16:
        O(r4, r3, r7.getString("errorMessage", "HSDP service cancelled"));
        return;
    L18:
        N(r4);
        return;
    L20:
        O(r4, r3, r7.getString("errorMessage", "HSDP service error"));
        return;
    L22:
        P(r4);
        return;
    L24:
        zze(r4);
        return;
    L26:
        Q(r4);
        return;
    L28:
        O(r4, r3, r7.getString("errorMessage", "HSDP service unknown status"));
        return;
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzj
    public final void zzb(Bundle r3) {
        this.f34378a.e();
    }

    abstract void zze(String r3);
}
