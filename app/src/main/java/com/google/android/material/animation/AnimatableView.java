package com.google.android.material.animation;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface AnimatableView {

    public interface Listener {
        void onAnimationEnd();
    }

    void startAnimation(@NonNull Listener r3);

    void stopAnimation();
}
