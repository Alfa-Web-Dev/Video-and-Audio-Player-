package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzb extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ View zza;
    final /* synthetic */ zzg zzb;

    zzb(zzh r3, View r4, boolean r5, zzg r6) {
        this.zza = r4;
        this.zzb = r6;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent r3) {
        if (this.zza.getParent() == null) goto L5;
        this.zza.performClick();
    L5:
        this.zzb.zzb();
        return true;
    }
}
