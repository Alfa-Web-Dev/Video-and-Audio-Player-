package com.google.android.gms.internal.cloudmessaging;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class zzf extends Handler {
    private final Looper zza;

    public zzf() {
        this.zza = Looper.getMainLooper();
    }

    public zzf(Looper r3) {
        super(r3);
        this.zza = Looper.getMainLooper();
    }

    public zzf(Looper r3, Handler.Callback r4) {
        super(r3, r4);
        this.zza = Looper.getMainLooper();
    }
}
