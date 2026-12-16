package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends View {
    private Paint jdl;
    private final RectF lej;
    private int nf;
    private Paint no;
    private int qam;
    private int qgq;
    private Paint sh;
    private int wc;

    public xi(Context r3) {
        super(r3);
        this.lej = new RectF();
        qam();
    }

    private void qam() {
        Paint r3 = new Paint();
        this.sh = r3;
        r3.setAntiAlias(true);
        Paint r4 = new Paint();
        this.no = r4;
        r4.setAntiAlias(true);
        Paint r5 = new Paint();
        this.jdl = r5;
        r5.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        super.onDraw(r9);
        RectF r3 = this.lej;
        int r4 = this.wc;
        r9.drawRoundRect(r3, r4, r4, this.jdl);
        RectF r5 = this.lej;
        int r6 = this.wc;
        r9.drawRoundRect(r5, r6, r6, this.sh);
        int r7 = this.qam;
        int r8 = this.nf;
        r9.drawLine(r7 * 0.3f, r8 * 0.3f, r7 * 0.7f, r8 * 0.7f, this.no);
        int r10 = this.qam;
        int r11 = this.nf;
        r9.drawLine(r10 * 0.7f, r11 * 0.3f, r10 * 0.3f, r11 * 0.7f, this.no);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.qam = r3;
        this.nf = r4;
        RectF r7 = this.lej;
        int r8 = this.qgq;
        r7.set(r8, r8, r3 - r8, r4 - r8);
    }

    public void setBgColor(int r3) {
        this.jdl.setStyle(Paint.Style.FILL);
        this.jdl.setColor(r3);
    }

    public void setDislikeColor(int r3) {
        this.no.setColor(r3);
    }

    public void setDislikeWidth(int r3) {
        this.no.setStrokeWidth(r3);
    }

    public void setRadius(int r3) {
        this.wc = r3;
    }

    public void setStrokeColor(int r3) {
        this.sh.setStyle(Paint.Style.STROKE);
        this.sh.setColor(r3);
    }

    public void setStrokeWidth(int r3) {
        this.sh.setStrokeWidth(r3);
        this.qgq = r3;
    }
}
