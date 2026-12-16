package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class zzg extends Handler {
    private final Looper zza;

    public zzg() {
        this.zza = Looper.getMainLooper();
    }

    public zzg(Looper r3) {
        super(r3);
        this.zza = Looper.getMainLooper();
    }

    public zzg(Looper r3, Handler.Callback r4) {
        super(r3, r4);
        this.zza = Looper.getMainLooper();
    }
}
