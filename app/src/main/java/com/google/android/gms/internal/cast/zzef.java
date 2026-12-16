package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzef {
    private Runnable zza;
    private Choreographer.FrameCallback zzb;

    public zzef() {
    }

    public abstract void zza(long r3);

    @TargetApi(16)
    final Choreographer.FrameCallback zzb() {
        if (this.zzb != null) goto L6;
        this.zzb = new zzee(this);
    L6:
        return this.zzb;
    }

    final Runnable zzc() {
        if (this.zza != null) goto L6;
        this.zza = new zzed(this);
    L6:
        return this.zza;
    }
}
