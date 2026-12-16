package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class zao extends Handler {
    private final Looper zaa;

    public zao() {
        this.zaa = Looper.getMainLooper();
    }

    public zao(Looper r3) {
        super(r3);
        this.zaa = Looper.getMainLooper();
    }

    public zao(Looper r3, Handler.Callback r4) {
        super(r3, r4);
        this.zaa = Looper.getMainLooper();
    }
}
