package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class rmk extends com.bytedance.sdk.openadsdk.core.jdl.qgq {
    private int lej;
    private RectF nf;
    private Paint qam;

    public rmk(Context r3) {
        this(r3, null);
    }

    private void qam() {
        setTextColor(-1);
        Paint r3 = new Paint();
        this.qam = r3;
        r3.setStyle(Paint.Style.FILL_AND_STROKE);
        this.qam.setColor(Color.parseColor("#99333333"));
        this.qam.setAntiAlias(true);
        this.qam.setStrokeWidth(0.0f);
        this.nf = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r6) {
        RectF r3 = this.nf;
        float r4 = r3.bottom;
        r6.drawRoundRect(r3, r4 / 2.0f, r4 / 2.0f, this.qam);
        float r5 = getPaint().measureText(getText().toString());
        r6.translate((this.nf.right / 2.0f) - (r5 / 2.0f), 0.0f);
        super.onDraw(r6);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.qgq, android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        int r6 = getMeasuredWidth();
        int r7 = getMeasuredHeight();
        if (r6 <= 0) goto L10;
        if (r7 <= 0) goto L10;
        int r3 = (int) getPaint().measureText("00");
        this.lej = r3;
        if (r6 >= r3) goto L8;
        r6 = r3;
    L8:
        int r8 = r6 + ((r7 / 2) * 2);
        setMeasuredDimension(r8, r7);
        this.nf.set(0.0f, 0.0f, r8, r7);
        return;
    L10:
        this.nf.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public rmk(Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public rmk(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.lej = 0;
        qam();
    }
}
