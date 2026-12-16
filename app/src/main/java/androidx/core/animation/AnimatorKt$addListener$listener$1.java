package androidx.core.animation;

import android.animation.Animator;
import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animator", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    final /* synthetic */ Function1<Animator, Unit> $onCancel;
    final /* synthetic */ Function1<Animator, Unit> $onEnd;
    final /* synthetic */ Function1<Animator, Unit> $onRepeat;
    final /* synthetic */ Function1<Animator, Unit> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(Function1<? super Animator, Unit> r3, Function1<? super Animator, Unit> r4, Function1<? super Animator, Unit> r5, Function1<? super Animator, Unit> r6) {
        this.$onRepeat = r3;
        this.$onEnd = r4;
        this.$onCancel = r5;
        this.$onStart = r6;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator r3) {
        this.$onCancel.invoke(r3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator r3) {
        this.$onEnd.invoke(r3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator r3) {
        this.$onRepeat.invoke(r3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator r3) {
        this.$onStart.invoke(r3);
    }
}
