package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class mug extends com.bytedance.sdk.openadsdk.core.jdl.lej {
    public float qam;

    public mug(Context r3) {
        this(r3, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.lej, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r8, int r9) {
        int r3 = View.MeasureSpec.getMode(r8);
        int r10 = View.MeasureSpec.getSize(r8);
        int r4 = View.MeasureSpec.getMode(r9);
        int r11 = View.MeasureSpec.getSize(r9);
        int r5 = getLayoutParams().width;
        int r6 = getLayoutParams().height;
        float r7 = this.qam;
        if (r7 > 0.0f) goto L5;
    L9:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r10, r3), View.MeasureSpec.makeMeasureSpec(r11, r4));
        return;
    L5:
        if (r5 != (-2)) goto L7;
        r10 = (int) (r11 * r7);
        r3 = 1073741824;
        goto L9
    L7:
        if (r6 != (-2)) goto L9;
        r11 = (int) (r10 / r7);
        r4 = 1073741824;
        goto L9
    }

    public void setRatio(float r3) {
        this.qam = r3;
    }

    public mug(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public mug(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.qam = 0.0f;
    }
}
