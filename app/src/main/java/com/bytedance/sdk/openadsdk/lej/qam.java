package com.bytedance.sdk.openadsdk.lej;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends com.bytedance.sdk.openadsdk.core.jdl.qgq {
    private boolean lej;
    private float nf;
    private Paint qam;
    private int sh;

    public qam(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        this.nf = yfq.qam(getContext(), 8.0f);
        this.qam = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        qam(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.qgq, android.widget.TextView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        this.sh = getMeasuredHeight();
        ViewGroup.LayoutParams r5 = getLayoutParams();
        if (r5 != null) goto L5;
        r5 = new ViewGroup.LayoutParams(-2, this.sh);
    L6:
        setLayoutParams(r5);
        return;
    L5:
        r5.height = this.sh;
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.qgq, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(r3);
        int r4 = this.sh;
        if (r4 == 0) goto L7;
        if (r3 == null) goto L8;
        r3.height = r4;
        return;
    L8:
        return;
    }

    public void setMinTextSize(float r3) {
        if (r3 > 0.0f) goto L5;
        return;
    L5:
        this.nf = r3;
    }

    private void qam(String r4, int r5) {
        if (this.lej == true) goto L17;
        if (r5 <= 0) goto L16;
        float r3 = getTextSize();
        this.qam.set(getPaint());
        int r6 = (r5 - getPaddingLeft()) - getPaddingRight();
        float r7 = qam(r3, r4);
    L8:
        if (r7 <= r6) goto L12;
        r3 = r3 - 1.0f;
        this.qam.setTextSize(r3);
        if (r3 <= this.nf) goto L12;
        r7 = qam(r3, r4);
    L12:
        setTextSize(0, r3);
        this.lej = true;
        return;
    L16:
        return;
    }

    private float qam(float r3, String r4) {
        this.qam.setTextSize(r3);
        return this.qam.measureText(r4);
    }
}
