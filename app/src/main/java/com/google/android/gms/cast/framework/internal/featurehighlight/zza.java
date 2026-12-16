package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ zzh zza;

    zza(zzh r3) {
        this.zza = r3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent r4) {
        float r3 = r4.getX();
        float r5 = r4.getY();
        zzh r6 = this.zza;
        if (zzh.zzc(r6) != null) goto L5;
        return true;
    L5:
        if (zzh.zzm(r6, r3, r5) == true) goto L7;
    L8:
        zzh.zzc(this.zza).zza();
        return true;
    L7:
        if (zzh.zze(this.zza).zzg(r3, r5) == false) goto L8;
        return true;
    }
}
