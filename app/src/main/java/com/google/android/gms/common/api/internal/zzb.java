package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzb implements Runnable {
    final /* synthetic */ LifecycleCallback zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzc zzc;

    zzb(zzc r3, LifecycleCallback r4, String r5) {
        this.zza = r4;
        this.zzb = r5;
        Objects.requireNonNull(r3);
        this.zzc = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc r3 = this.zzc;
        if (r3.zzm() <= 0) goto L10;
        LifecycleCallback r4 = this.zza;
        if (r3.zzn() == null) goto L7;
        String r5 = this.zzb;
        Bundle r6 = r3.zzn().getBundle(r5);
    L8:
        r4.onCreate(r6);
        goto L10
    L7:
        r6 = null;
    L10:
        if (r3.zzm() < 2) goto L13;
        this.zza.onStart();
    L13:
        if (r3.zzm() < 3) goto L16;
        this.zza.onResume();
    L16:
        if (r3.zzm() < 4) goto L19;
        this.zza.onStop();
    L19:
        if (r3.zzm() < 5) goto L22;
        this.zza.onDestroy();
        return;
    }
}
