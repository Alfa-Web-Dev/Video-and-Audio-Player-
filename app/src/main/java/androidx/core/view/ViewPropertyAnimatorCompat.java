package androidx.core.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPropertyAnimatorCompat {
    private final WeakReference<View> mView;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static ViewPropertyAnimator translationZ(ViewPropertyAnimator r3, float r4) {
            return r3.translationZ(r4);
        }

        static ViewPropertyAnimator translationZBy(ViewPropertyAnimator r3, float r4) {
            return r3.translationZBy(r4);
        }

        static ViewPropertyAnimator z(ViewPropertyAnimator r3, float r4) {
            return r3.z(r4);
        }

        static ViewPropertyAnimator zBy(ViewPropertyAnimator r3, float r4) {
            return r3.zBy(r4);
        }
    }

    ViewPropertyAnimatorCompat(View r3) {
        this.mView = new WeakReference(r3);
    }

    public static /* synthetic */ void a(ViewPropertyAnimatorUpdateListener r3, View r4, ValueAnimator r5) {
        r3.onAnimationUpdate(r4);
    }

    private void setListenerInternal(final View r3, final ViewPropertyAnimatorListener r4) {
        if (r4 == null) goto L5;
        r3.animate().setListener(new AnonymousClass1(this, r4, r3));
        return;
    L5:
        r3.animate().setListener(null);
    }

    @NonNull
    public ViewPropertyAnimatorCompat alpha(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().alpha(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat alphaBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().alphaBy(r3);
    L5:
        return this;
    }

    public void cancel() {
        View r3 = this.mView.get();
        if (r3 == null) goto L6;
        r3.animate().cancel();
        return;
    }

    public long getDuration() {
        View r3 = this.mView.get();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.animate().getDuration();
    }

    @Nullable
    public Interpolator getInterpolator() {
        View r3 = this.mView.get();
        if (r3 != null) goto L5;
        return null;
    L5:
        return (Interpolator) r3.animate().getInterpolator();
    }

    public long getStartDelay() {
        View r3 = this.mView.get();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.animate().getStartDelay();
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotation(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotation(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotationBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotationBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotationX(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotationX(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotationXBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotationXBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotationY(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotationY(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat rotationYBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().rotationYBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat scaleX(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().scaleX(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat scaleXBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().scaleXBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat scaleY(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().scaleY(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat scaleYBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().scaleYBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat setDuration(long r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().setDuration(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat setInterpolator(@Nullable Interpolator r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().setInterpolator(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat setListener(@Nullable ViewPropertyAnimatorListener r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        setListenerInternal(r4, r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat setStartDelay(long r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().setStartDelay(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat setUpdateListener(@Nullable final ViewPropertyAnimatorUpdateListener r3) {
        final View r4 = this.mView.get();
        if (r4 == null) goto L8;
        if (r3 == null) goto L6;
        ValueAnimator.AnimatorUpdateListener r5 = new k0(r3, r4);
    L7:
        r4.animate().setUpdateListener(r5);
        goto L8
    L6:
        r5 = null;
    L8:
        return this;
    }

    public void start() {
        View r3 = this.mView.get();
        if (r3 == null) goto L6;
        r3.animate().start();
        return;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationX(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().translationX(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationXBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().translationXBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationY(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().translationY(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationYBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().translationYBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationZ(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        Api21Impl.translationZ(r4.animate(), r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat translationZBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        Api21Impl.translationZBy(r4.animate(), r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat withEndAction(@NonNull Runnable r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().withEndAction(r3);
    L5:
        return this;
    }

    @NonNull
    @SuppressLint({"WrongConstant"})
    public ViewPropertyAnimatorCompat withLayer() {
        View r3 = this.mView.get();
        if (r3 == null) goto L5;
        r3.animate().withLayer();
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat withStartAction(@NonNull Runnable r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().withStartAction(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat x(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().x(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat xBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().xBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat y(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().y(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat yBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        r4.animate().yBy(r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat z(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        Api21Impl.z(r4.animate(), r3);
    L5:
        return this;
    }

    @NonNull
    public ViewPropertyAnimatorCompat zBy(float r3) {
        View r4 = this.mView.get();
        if (r4 == null) goto L5;
        Api21Impl.zBy(r4.animate(), r3);
    L5:
        return this;
    }
}
