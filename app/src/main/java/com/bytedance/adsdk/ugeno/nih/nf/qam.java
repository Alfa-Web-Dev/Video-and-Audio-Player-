package com.bytedance.adsdk.ugeno.nih.nf;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.mug;
import com.bytedance.adsdk.ugeno.jdl;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends FrameLayout {
    private Map<Integer, mug> nf;
    private jdl qam;

    public qam(Context r3) {
        super(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.qgq();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        Map<Integer, mug> r4 = this.nf;
        if (r4 == null) goto L9;
        if (r4.containsKey(4) == false) goto L9;
        return true;
    L9:
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        jdl r8 = this.qam;
        if (r8 == null) goto L5;
        r8.wc();
    L5:
        super.onLayout(r3, r4, r5, r6, r7);
        jdl r9 = this.qam;
        if (r9 == null) goto L9;
        r9.qam(r4, r5, r6, r7);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        jdl r5 = this.qam;
        if (r5 == null) goto L5;
        int[] r6 = r5.qam(r3, r4);
        super.onMeasure(r6[0], r6[1]);
    L6:
        jdl r7 = this.qam;
        if (r7 == null) goto L10;
        r7.jdl();
        return;
    L10:
        return;
    L5:
        super.onMeasure(r3, r4);
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        jdl r7 = this.qam;
        if (r7 == null) goto L6;
        r7.nf(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        jdl r4 = this.qam;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public void qam(jdl r3) {
        this.qam = r3;
    }

    public void setEventMap(Map<Integer, mug> r3) {
        this.nf = r3;
    }
}
