package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class qi extends com.bytedance.sdk.openadsdk.core.jdl.sh {
    private RectF nf;
    private Paint qam;

    public qi(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        Paint r3 = new Paint();
        this.qam = r3;
        r3.setStyle(Paint.Style.FILL_AND_STROKE);
        this.qam.setColor(Color.parseColor("#99333333"));
        this.qam.setAntiAlias(true);
        this.qam.setStrokeWidth(0.0f);
        this.nf = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r3 = this.nf;
        r5.drawRoundRect(r3, r3.right / 2.0f, r3.bottom / 2.0f, this.qam);
        super.onDraw(r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.sh, android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.nf.right == getMeasuredWidth()) goto L5;
    L8:
        this.nf.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        return;
    L5:
        if (this.nf.bottom != getMeasuredHeight()) goto L8;
    }
}
