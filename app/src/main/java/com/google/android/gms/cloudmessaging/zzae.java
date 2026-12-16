package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
final class zzae extends com.google.android.gms.internal.cloudmessaging.zzf {
    final /* synthetic */ Rpc zza;

    zzae(Rpc r3, Looper r4) {
        this.zza = r3;
        super(r4);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        Rpc.zzc(this.zza, r3);
    }
}
