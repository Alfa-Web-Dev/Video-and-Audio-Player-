package com.google.android.material.dialog;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class InsetDialogOnTouchListener implements View.OnTouchListener {

    @NonNull
    private final Dialog dialog;
    private final int leftInset;
    private final int prePieSlop;
    private final int topInset;

    public InsetDialogOnTouchListener(@NonNull Dialog r3, @NonNull Rect r4) {
        this.dialog = r3;
        this.leftInset = r4.left;
        this.topInset = r4.top;
        this.prePieSlop = ViewConfiguration.get(r3.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NonNull View r6, @NonNull MotionEvent r7) {
        View r3 = r6.findViewById(R.id.content);
        int r4 = this.leftInset + r3.getLeft();
        int r5 = r3.getWidth() + r4;
        int r8 = this.topInset + r3.getTop();
        if (new RectF(r4, r8, r5, r3.getHeight() + r8).contains(r7.getX(), r7.getY()) == false) goto L5;
        return false;
    L5:
        MotionEvent r9 = MotionEvent.obtain(r7);
        if (r7.getAction() != 1) goto L9;
        r9.setAction(4);
    L9:
        if (Build.VERSION.SDK_INT >= 28) goto L11;
        r9.setAction(0);
        int r10 = this.prePieSlop;
        r9.setLocation((-r10) - 1, (-r10) - 1);
    L11:
        r6.performClick();
        return this.dialog.onTouchEvent(r9);
    }
}
