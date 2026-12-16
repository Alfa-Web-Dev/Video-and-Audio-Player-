package com.bytedance.sdk.openadsdk.qi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends View {
    private float lej;
    private float nf;
    private final Paint qam;

    public qam(Context r3) {
        super(r3);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint r4 = new Paint();
        this.qam = r4;
        r4.setColor(-1);
        r4.setStyle(Paint.Style.FILL);
        r4.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        float r3 = this.lej;
        if (r3 <= 0.0f) goto L6;
        float r4 = this.nf;
        r7.drawLine(0.0f, r4, r3, r4, this.qam);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        float r7 = r4;
        this.nf = (1.0f * r7) / 2.0f;
        this.qam.setStrokeWidth(r7);
    }

    public void setProgress(float r3) {
        this.lej = getWidth() * r3;
        invalidate();
    }
}
