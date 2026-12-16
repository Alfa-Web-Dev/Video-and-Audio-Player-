package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final Runnable mRunnable;
    private final View mView;
    private ViewTreeObserver mViewTreeObserver;

    private OneShotPreDrawListener(View r3, Runnable r4) {
        this.mView = r3;
        this.mViewTreeObserver = r3.getViewTreeObserver();
        this.mRunnable = r4;
    }

    @NonNull
    public static OneShotPreDrawListener add(@NonNull View r3, @NonNull Runnable r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        OneShotPreDrawListener r5 = new OneShotPreDrawListener(r3, r4);
        r3.getViewTreeObserver().addOnPreDrawListener(r5);
        r3.addOnAttachStateChangeListener(r5);
        return r5;
    L7:
        throw new NullPointerException("runnable == null");
    L9:
        throw new NullPointerException("view == null");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        removeListener();
        this.mRunnable.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View r3) {
        this.mViewTreeObserver = r3.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View r3) {
        removeListener();
    }

    public void removeListener() {
        if (this.mViewTreeObserver.isAlive() == false) goto L5;
        this.mViewTreeObserver.removeOnPreDrawListener(this);
    L6:
        this.mView.removeOnAttachStateChangeListener(this);
        return;
    L5:
        this.mView.getViewTreeObserver().removeOnPreDrawListener(this);
        goto L6
    }
}
