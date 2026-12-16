package com.google.android.gms.internal.cast;

import android.animation.Animator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeb extends zzdz {
    protected final Animator zza;
    private final int zzb;
    private int zzc;
    private final zzef zzd;

    private zzeb(Animator r3, int r4, @Nullable Runnable r5) {
        this.zzd = new zzea(this);
        this.zza = r3;
        this.zzb = -1;
    }

    static /* bridge */ /* synthetic */ int zzb(zzeb r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ void zzc(zzeb r3, int r4) {
        r3.zzc = r4;
    }

    public static void zzd(Animator r3, int r4, @Nullable Runnable r5) {
        r3.addListener(new zzeb(r3, -1, null));
    }

    static /* bridge */ /* synthetic */ boolean zze(zzeb r3) {
        if (r3.zzb != (-1)) goto L6;
        return false;
    L6:
        if (r3.zzc < 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        if (zza(r3) == true) goto L6;
        zzei.zzb().zza(this.zzd);
        return;
    }
}
