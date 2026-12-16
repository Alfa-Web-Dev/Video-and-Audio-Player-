package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzlx implements Runnable {
    final /* synthetic */ zzmb zza;

    zzlx(zzmb r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmb r3 = this.zza;
        r3.zza = r3.zzw();
    }
}
