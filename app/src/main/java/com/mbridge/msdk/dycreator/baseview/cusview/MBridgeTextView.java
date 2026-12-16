package com.mbridge.msdk.dycreator.baseview.cusview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ObjectAnimator f53058a;

    public MBridgeTextView(Context r3) {
        super(r3);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator r3 = this.f53058a;
        if (r3 == null) goto L11;
        r3.start();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator r3 = this.f53058a;
        if (r3 == null) goto L11;
        r3.cancel();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void setObjectAnimator(ObjectAnimator r3) {
        this.f53058a = r3;
    }

    public MBridgeTextView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public MBridgeTextView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
