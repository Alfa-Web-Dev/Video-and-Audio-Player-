package com.squareup.picasso;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
class DeferredRequestCreator implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    @VisibleForTesting
    Callback callback;
    private final RequestCreator creator;

    @VisibleForTesting
    final WeakReference<ImageView> target;

    DeferredRequestCreator(RequestCreator r3, ImageView r4, Callback r5) {
        this.creator = r3;
        this.target = new WeakReference(r4);
        this.callback = r5;
        r4.addOnAttachStateChangeListener(this);
        if (r4.getWindowToken() == null) goto L6;
        onViewAttachedToWindow(r4);
        return;
    }

    void cancel() {
        this.creator.clearTag();
        this.callback = null;
        ImageView r3 = this.target.get();
        if (r3 == null) goto L10;
        this.target.clear();
        r3.removeOnAttachStateChangeListener(this);
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        if (r4.isAlive() == false) goto L9;
        r4.removeOnPreDrawListener(this);
        return;
    L9:
        return;
    }

    Object getTag() {
        return this.creator.getTag();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView r3 = this.target.get();
        if (r3 != null) goto L5;
        return true;
    L5:
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        if (r4.isAlive() == true) goto L8;
        return true;
    L8:
        int r5 = r3.getWidth();
        int r6 = r3.getHeight();
        if (r5 <= 0) goto L13;
        if (r6 <= 0) goto L13;
        r3.removeOnAttachStateChangeListener(this);
        r4.removeOnPreDrawListener(this);
        this.target.clear();
        this.creator.unfit().resize(r5, r6).into(r3, this.callback);
    L13:
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r3) {
        r3.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r3) {
        r3.getViewTreeObserver().removeOnPreDrawListener(this);
    }
}
