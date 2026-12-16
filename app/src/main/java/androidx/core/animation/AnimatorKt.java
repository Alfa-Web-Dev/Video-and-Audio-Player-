package androidx.core.animation;

import android.animation.Animator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a¡\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0006\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001aT\u0010\f\u001a\u00020\r*\u00020\u00022#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u001a2\u0010\u0010\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0012\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a-\u0010\u0013\u001a\u00020\r*\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u001a2\u0010\u0014\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a-\u0010\u0015\u001a\u00020\r*\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u001a2\u0010\u0016\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b¨\u0006\u0017"}, d2 = {"addListener", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "onEnd", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animator", "", "onStart", "onCancel", "onRepeat", "addPauseListener", "Landroid/animation/Animator$AnimatorPauseListener;", "onResume", "onPause", "doOnCancel", "action", "doOnEnd", "doOnPause", "doOnRepeat", "doOnResume", "doOnStart", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class AnimatorKt {
    @NotNull
    public static final Animator.AnimatorListener addListener(@NotNull Animator r3, @NotNull Function1<? super Animator, Unit> r4, @NotNull Function1<? super Animator, Unit> r5, @NotNull Function1<? super Animator, Unit> r6, @NotNull Function1<? super Animator, Unit> r7) {
        AnimatorKt$addListener$listener$1 r8 = new AnimatorKt$addListener$listener$1(r7, r4, r6, r5);
        r3.addListener(r8);
        return r8;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator r3, Function1 r4, Function1 r5, Function1 r6, Function1 r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = AnonymousClass1.INSTANCE;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = AnonymousClass2.INSTANCE;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = AnonymousClass3.INSTANCE;
    L12:
        if ((r8 & 8) == 0) goto L14;
        r7 = AnonymousClass4.INSTANCE;
    L14:
        AnimatorKt$addListener$listener$1 r10 = new AnimatorKt$addListener$listener$1(r7, r4, r6, r5);
        r3.addListener(r10);
        return r10;
    }

    @NotNull
    public static final Animator.AnimatorPauseListener addPauseListener(@NotNull Animator r3, @NotNull final Function1<? super Animator, Unit> r4, @NotNull final Function1<? super Animator, Unit> r5) {
        Animator.AnimatorPauseListener r6 = new AnimatorKt$addPauseListener$listener$1(r5, r4);
        r3.addPauseListener(r6);
        return r6;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator r3, Function1 r4, Function1 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = C04671.INSTANCE;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = C04682.INSTANCE;
    L9:
        return addPauseListener(r3, r4, r5);
    }

    @NotNull
    public static final Animator.AnimatorListener doOnCancel(@NotNull Animator r3, @NotNull final Function1<? super Animator, Unit> r4) {
        Animator.AnimatorListener r5 = new AnimatorKt$doOnCancel$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Animator.AnimatorListener doOnEnd(@NotNull Animator r3, @NotNull final Function1<? super Animator, Unit> r4) {
        Animator.AnimatorListener r5 = new AnimatorKt$doOnEnd$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Animator.AnimatorPauseListener doOnPause(@NotNull Animator r3, @NotNull Function1<? super Animator, Unit> r4) {
        return addPauseListener$default(r3, null, r4, 1, null);
    }

    @NotNull
    public static final Animator.AnimatorListener doOnRepeat(@NotNull Animator r3, @NotNull final Function1<? super Animator, Unit> r4) {
        Animator.AnimatorListener r5 = new AnimatorKt$doOnRepeat$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Animator.AnimatorPauseListener doOnResume(@NotNull Animator r3, @NotNull Function1<? super Animator, Unit> r4) {
        return addPauseListener$default(r3, r4, null, 2, null);
    }

    @NotNull
    public static final Animator.AnimatorListener doOnStart(@NotNull Animator r3, @NotNull final Function1<? super Animator, Unit> r4) {
        Animator.AnimatorListener r5 = new AnimatorKt$doOnStart$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }
}
