package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends View {
    private int cd;
    private Paint dvi;
    private float jdl;
    private float lej;
    private float mug;
    private int nf;
    private Paint nih;
    private boolean no;
    private float oe;
    private int qam;
    private List<Integer> qgq;
    private int sh;
    private int wc;
    private List<Integer> xi;

    public sh(Context r3) {
        this(r3, null);
    }

    private void lej() {
        Paint r3 = new Paint();
        this.nih = r3;
        r3.setAntiAlias(true);
        this.nih.setStrokeWidth(this.cd);
        this.qgq.add(255);
        this.xi.add(0);
        Paint r4 = new Paint();
        this.dvi = r4;
        r4.setAntiAlias(true);
        this.dvi.setColor(Color.parseColor("#0FFFFFFF"));
        this.dvi.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus() == false) goto L6;
        super.invalidate();
        return;
    }

    public void nf() {
        this.no = false;
        this.xi.clear();
        this.qgq.clear();
        this.qgq.add(255);
        this.xi.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas r11) {
        this.nih.setShader(new LinearGradient(this.oe, 0.0f, this.mug, getMeasuredHeight(), -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        int r3 = 0;
    L3:
        int r4 = 1;
        if (r3 >= this.qgq.size()) goto L17;
        Integer r5 = this.qgq.get(r3);
        this.nih.setAlpha(r5.intValue());
        Integer r6 = this.xi.get(r3);
        if ((this.lej + r6.intValue()) >= this.jdl) goto L9;
        r11.drawCircle(this.oe, this.mug, this.lej + r6.intValue(), this.nih);
    L9:
        if (r5.intValue() <= 0) goto L16;
        if (r6.intValue() >= this.jdl) goto L16;
        List<Integer> r7 = this.qgq;
        if ((r5.intValue() - this.wc) <= 0) goto L15;
        r4 = r5.intValue() - (this.wc * 3);
    L15:
        r7.set(r3, Integer.valueOf(r4));
        this.xi.set(r3, Integer.valueOf(r6.intValue() + this.wc));
    L16:
        r3 = r3 + 1;
        goto L3
    L17:
        List<Integer> r8 = this.xi;
        if (r8.get(r8.size() - 1).intValue() < (this.jdl / this.sh)) goto L21;
        this.qgq.add(255);
        this.xi.add(0);
    L21:
        if (this.xi.size() < 3) goto L23;
        this.xi.remove(0);
        this.qgq.remove(0);
    L23:
        this.nih.setAlpha(255);
        this.nih.setColor(this.nf);
        r11.drawCircle(this.oe, this.mug, this.lej, this.dvi);
        if (this.no == false) goto L31;
        invalidate();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        int r5 = View.MeasureSpec.getSize(r3);
        int r6 = View.MeasureSpec.getSize(r4);
        setMeasuredDimension(Math.min(r5, r6), Math.min(r5, r6));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        float r7 = r3 / 2.0f;
        this.oe = r7;
        this.mug = r4 / 2.0f;
        float r8 = r7 - (this.cd / 2.0f);
        this.jdl = r8;
        this.lej = r8 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        if (r3 == false) goto L6;
        invalidate();
        return;
    }

    public void qam() {
        this.no = true;
        invalidate();
    }

    public void setColor(int r3) {
        this.qam = r3;
    }

    public void setCoreColor(int r3) {
        this.nf = r3;
    }

    public void setCoreRadius(int r3) {
        this.lej = r3;
    }

    public void setDiffuseSpeed(int r3) {
        this.wc = r3;
    }

    public void setDiffuseWidth(int r3) {
        this.sh = r3;
    }

    public void setMaxWidth(int r3) {
        this.jdl = r3;
    }

    public sh(Context r3, AttributeSet r4) {
        this(r3, r4, -1);
    }

    public sh(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.qam = -1;
        this.nf = SupportMenu.CATEGORY_MASK;
        this.lej = 18.0f;
        this.sh = 3;
        this.jdl = 50.0f;
        this.wc = 2;
        this.no = false;
        this.qgq = new ArrayList();
        this.xi = new ArrayList();
        this.cd = 24;
        lej();
    }
}
