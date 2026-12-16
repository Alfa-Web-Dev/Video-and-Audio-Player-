package com.bytedance.sdk.openadsdk.lej;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class dvi extends View {
    private final int qam;

    public dvi(Context r3) {
        this(r3, Color.parseColor("#25000000"));
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        setMeasuredDimension(getMeasuredWidth(), this.qam);
    }

    public dvi(Context r3, int r4) {
        super(r3);
        setBackgroundColor(r4);
        this.qam = yfq.nf(getContext(), 0.66f);
    }
}
