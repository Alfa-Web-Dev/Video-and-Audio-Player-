package androidx.core.view;

import android.os.CancellationSignal;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n2 {
    public static /* bridge */ /* synthetic */ void a(WindowInsetsController r3, int r4, long r5, Interpolator r6, CancellationSignal r7, WindowInsetsAnimationControlListener r8) {
        r3.controlWindowInsetsAnimation(r4, r5, r6, r7, r8);
    }
}
