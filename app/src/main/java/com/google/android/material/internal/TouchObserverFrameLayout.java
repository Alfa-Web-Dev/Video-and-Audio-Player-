package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class TouchObserverFrameLayout extends FrameLayout {

    @Nullable
    private View.OnTouchListener onTouchListener;

    public TouchObserverFrameLayout(@NonNull Context r3) {
        super(r3);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        View.OnTouchListener r4 = this.onTouchListener;
        if (r4 == null) goto L6;
        r4.onTouch(this, r3);
    L6:
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.view.View
    public void setOnTouchListener(@Nullable View.OnTouchListener r3) {
        this.onTouchListener = r3;
    }

    public TouchObserverFrameLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public TouchObserverFrameLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
