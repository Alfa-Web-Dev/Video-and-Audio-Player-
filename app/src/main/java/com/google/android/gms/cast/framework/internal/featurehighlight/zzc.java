package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzc implements View.OnLayoutChangeListener {
    final /* synthetic */ zzh zza;

    zzc(zzh r3, Runnable r4) {
        this.zza = r3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        this.zza.zzk();
        this.zza.removeOnLayoutChangeListener(this);
    }
}
