package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(16)
final class zzeh extends zzei {
    private final Choreographer zza;

    public zzeh() {
        this.zza = Choreographer.getInstance();
    }

    @Override // com.google.android.gms.internal.cast.zzei
    public final void zza(zzef r3) {
        this.zza.postFrameCallback(r3.zzb());
    }
}
