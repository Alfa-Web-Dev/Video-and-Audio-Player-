package com.rocks.music;

import android.app.Activity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/view/View;", "shine", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/view/View;Landroid/app/Activity;)V", "videoplayer_freeRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShineAnimationKt {
    public static final void a(final View r3, Activity r4) {
        final Animation r5 = AnimationUtils.loadAnimation(r4, com.rocks.music.videoplayer.R.anim.shine_anim_left_rightt);     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        r3.startAnimation(r5);     // Catch: Throwable -> L7
    L5:
        r5.setAnimationListener(new ShineAnimationKt$shineAnimation$1(r3, r5));     // Catch: Throwable -> L7
        return;
    }
}
