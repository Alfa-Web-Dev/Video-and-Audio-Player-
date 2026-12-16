package androidx.core.transition;

import android.transition.Transition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001aÆ\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0006\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\r\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u000f\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0010\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0011\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0012\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b¨\u0006\u0013"}, d2 = {"addListener", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "onEnd", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "transition", "", "onStart", "onCancel", "onResume", "onPause", "doOnCancel", "action", "doOnEnd", "doOnPause", "doOnResume", "doOnStart", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class TransitionKt {
    @NotNull
    public static final Transition.TransitionListener addListener(@NotNull Transition r6, @NotNull Function1<? super Transition, Unit> r7, @NotNull Function1<? super Transition, Unit> r8, @NotNull Function1<? super Transition, Unit> r9, @NotNull Function1<? super Transition, Unit> r10, @NotNull Function1<? super Transition, Unit> r11) {
        TransitionKt$addListener$listener$1 r3 = new TransitionKt$addListener$listener$1(r7, r10, r11, r9, r8);
        r6.addListener(r3);
        return r3;
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition r3, Function1 r4, Function1 r5, Function1 r6, Function1 r7, Function1 r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = AnonymousClass1.INSTANCE;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = AnonymousClass2.INSTANCE;
    L8:
        Function1 r11 = r5;
        if ((r9 & 4) == 0) goto L12;
        r6 = AnonymousClass3.INSTANCE;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = AnonymousClass4.INSTANCE;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = AnonymousClass5.INSTANCE;
    L17:
        Function1 r12 = r6;
        TransitionKt$addListener$listener$1 r13 = new TransitionKt$addListener$listener$1(r4, r7, r8, r12, r11);
        r3.addListener(r13);
        return r13;
    }

    @NotNull
    public static final Transition.TransitionListener doOnCancel(@NotNull Transition r3, @NotNull final Function1<? super Transition, Unit> r4) {
        Transition.TransitionListener r5 = new TransitionKt$doOnCancel$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Transition.TransitionListener doOnEnd(@NotNull Transition r3, @NotNull final Function1<? super Transition, Unit> r4) {
        Transition.TransitionListener r5 = new TransitionKt$doOnEnd$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Transition.TransitionListener doOnPause(@NotNull Transition r3, @NotNull final Function1<? super Transition, Unit> r4) {
        Transition.TransitionListener r5 = new TransitionKt$doOnPause$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Transition.TransitionListener doOnResume(@NotNull Transition r3, @NotNull final Function1<? super Transition, Unit> r4) {
        Transition.TransitionListener r5 = new TransitionKt$doOnResume$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }

    @NotNull
    public static final Transition.TransitionListener doOnStart(@NotNull Transition r3, @NotNull final Function1<? super Transition, Unit> r4) {
        Transition.TransitionListener r5 = new TransitionKt$doOnStart$$inlined$addListener$default$1(r4);
        r3.addListener(r5);
        return r5;
    }
}
