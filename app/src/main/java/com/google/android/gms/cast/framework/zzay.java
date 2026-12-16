package com.google.android.gms.cast.framework;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzay extends zzat {
    final /* synthetic */ Session zza;

    /* synthetic */ zzay(Session r3, zzax r4) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final long zzb() {
        return this.zza.getSessionRemainingTimeMs();
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final IObjectWrapper zzc() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zzd(boolean r3) {
        this.zza.end(r3);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zze(@Nullable Bundle r3) {
        this.zza.onResuming(r3);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zzf(@Nullable Bundle r3) {
        this.zza.onStarting(r3);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zzg(@Nullable Bundle r3) {
        this.zza.resume(r3);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zzh(@Nullable Bundle r3) {
        this.zza.start(r3);
    }

    @Override // com.google.android.gms.cast.framework.zzau
    public final void zzi(@Nullable Bundle r3) {
        this.zza.zzi(r3);
    }
}
