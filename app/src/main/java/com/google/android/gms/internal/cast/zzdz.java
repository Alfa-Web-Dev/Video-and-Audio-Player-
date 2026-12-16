package com.google.android.gms.internal.cast;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes3.dex */
public class zzdz extends AnimatorListenerAdapter {
    private final SimpleArrayMap zza;

    public zzdz() {
        this.zza = new SimpleArrayMap();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        this.zza.put(r3, Boolean.TRUE);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
        this.zza.put(r3, Boolean.FALSE);
    }

    protected final boolean zza(Animator r3) {
        if (this.zza.containsKey(r3) == true) goto L5;
        return false;
    L5:
        if (((Boolean) this.zza.get(r3)).booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
