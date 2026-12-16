package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
class AnimatorTracker {

    @Nullable
    private Animator currentAnimator;

    AnimatorTracker() {
    }

    public void cancelCurrent() {
        Animator r3 = this.currentAnimator;
        if (r3 == null) goto L6;
        r3.cancel();
        return;
    }

    public void clear() {
        this.currentAnimator = null;
    }

    public void onNextAnimationStart(Animator r3) {
        cancelCurrent();
        this.currentAnimator = r3;
    }
}
