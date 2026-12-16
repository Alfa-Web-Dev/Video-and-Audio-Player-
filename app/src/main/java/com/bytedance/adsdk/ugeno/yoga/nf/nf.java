package com.bytedance.adsdk.ugeno.yoga.nf;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.dvi;
import com.bytedance.adsdk.ugeno.yoga.nih;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends ViewGroup {
    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if ((r3 instanceof nf) == false) goto L5;
        throw null;
    L5:
        nih r6 = dvi.qam();
        lej.qam(new lej.qam(r5), r6, r3);
        r6.qam(r3);
        r6.qam(new lej.nf());
        throw null;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        return r3 instanceof lej.qam;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new lej.qam(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return new lej.qam(r3);
    }

    public nih getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
