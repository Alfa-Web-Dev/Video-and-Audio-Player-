package com.rareprob.core_pulgin.plugins.reward.animation;

import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y0.a;
import y0.b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/animation/CoinCollectingAnimUtils;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parentView", "Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin;", "coin", "", "targetX", "targetY", "rotationXBy", "", TypedValues.TransitionType.S_DURATION, "", "c", "(Landroid/view/ViewGroup;Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin;FFFJ)V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoinCollectingAnimUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoinCollectingAnimUtils f59354a = null;

    static {
        f59354a = new CoinCollectingAnimUtils();
    }

    private CoinCollectingAnimUtils() {
    }

    public static /* synthetic */ void a(Coin r3) {
        d(r3);
    }

    public static /* synthetic */ void b(Coin r3, ViewGroup r4) {
        e(r3, r4);
    }

    private static final void d(Coin r3) {
        r3.setVisibility(0);
    }

    private static final void e(Coin r3, ViewGroup r4) {
        r3.setVisibility(8);
        r4.removeView(r3);
    }

    public final void c(final ViewGroup r3, final Coin r4, float r5, float r6, float r7, long r8) {
        Intrinsics.h(r3, "parentView");
        Intrinsics.h(r4, "coin");
        r4.animate().scaleXBy(-0.5f).alpha(1.0f).rotationXBy(r7).x(r5).y(r6).setDuration(r8).withStartAction(new a(r4)).withEndAction(new b(r4, r3)).start();
    }
}
