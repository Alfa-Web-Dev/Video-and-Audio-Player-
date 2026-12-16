package com.google.android.gms.ads.identifier;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzb extends Thread {
    final CountDownLatch zza;
    boolean zzb;
    private final WeakReference<AdvertisingIdClient> zzc;
    private final long zzd;

    public zzb(AdvertisingIdClient r3, long r4) {
        this.zzc = new WeakReference(r3);
        this.zzd = r4;
        this.zza = new CountDownLatch(1);
        this.zzb = false;
        start();
    }

    private final void zza() {
        AdvertisingIdClient r3 = this.zzc.get();
        if (r3 == null) goto L6;
        r3.zza();
        this.zzb = true;
        return;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
    L6:
        zza();
        return;
    L3:
        if (this.zza.await(this.zzd, TimeUnit.MILLISECONDS) == true) goto L10;
        zza();     // Catch: InterruptedException -> L6
        return;
    }
}
