package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ClickInterceptorRelativeLayout extends RelativeLayout {
    public ClickInterceptorRelativeLayout(Context r3) {
        super(r3);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        return false;
    }
}
