package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class qi extends View {
    private View nf;
    private final qam qam;

    public interface qam {
        View qam(Context r3);
    }

    public qi(Context r3, qam r4) {
        super(r3);
        this.qam = r4;
        qam();
    }

    private View nf() {
        if (this.nf != null) goto L8;
        qam r3 = this.qam;
        if (r3 == null) goto L8;
        this.nf = r3.qam(getContext());
        ViewParent r4 = getParent();
        qam(this.nf, (ViewGroup) r4);
    L8:
        return this.nf;
    }

    private void qam() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void dispatchDraw(Canvas r3) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas r3) {
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        View r4 = this.nf;
        if (r4 == null) goto L6;
        r4.setVisibility(r3);
        return;
    L6:
        super.setVisibility(r3);
        if (r3 != 0) goto L9;
    L12:
        nf();
        return;
    L9:
        if (r3 == 4) goto L12;
    }

    private void qam(View r3, ViewGroup r4) {
        int r5 = r4.indexOfChild(this);
        r4.removeViewInLayout(this);
        ViewGroup.LayoutParams r6 = getLayoutParams();
        if (r6 == null) goto L6;
        r4.addView(r3, r5, r6);
        return;
    L6:
        r4.addView(r3, r5);
    }
}
