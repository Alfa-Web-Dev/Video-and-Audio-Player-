package com.google.android.gms.cast.framework;

import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends zzad {
    private final CastStateListener zza;

    public zzr(CastStateListener r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.framework.zzae
    public final IObjectWrapper zzb() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.cast.framework.zzae
    public final void zzc(int r3) {
        this.zza.onCastStateChanged(r3);
    }
}
