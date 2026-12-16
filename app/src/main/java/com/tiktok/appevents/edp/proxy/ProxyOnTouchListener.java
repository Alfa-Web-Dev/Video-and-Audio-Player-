package com.tiktok.appevents.edp.proxy;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyOnTouchListener implements View.OnTouchListener {
    ITouchListener listener;
    View.OnTouchListener originOnTouchListener;

    public ProxyOnTouchListener(ITouchListener r3, View.OnTouchListener r4) {
        this.listener = r3;
        this.originOnTouchListener = r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        View.OnTouchListener r5 = this.originOnTouchListener;
        if (r5 == null) goto L5;
        boolean r6 = r5.onTouch(r3, r4);
    L11:
        ITouchListener r7 = this.listener;     // Catch: Throwable -> L10
        if (r7 == null) goto L9;
        r7.onTouch(r3, r4);     // Catch: Throwable -> L10
    L9:
        return r6;
    L5:
        r6 = false;
        goto L11
    }
}
