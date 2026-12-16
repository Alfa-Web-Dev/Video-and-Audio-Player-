package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements MultiViewUpdateListener.Listener {
    public /* synthetic */ c() {
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public final void onAnimationUpdate(ValueAnimator r3, View r4) {
        MultiViewUpdateListener.a(r3, r4);
    }
}
