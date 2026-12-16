package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.framework.media.uicontroller.UIController;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcq extends UIController {
    private boolean zza;

    public zzcq() {
        this.zza = true;
    }

    public void zza(boolean r3) {
        this.zza = r3;
    }

    public abstract void zzb(long r3);

    public final boolean zzc() {
        return this.zza;
    }
}
