package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oe extends View {
    private LinearGradient cd;
    private Paint dvi;
    private int jdl;
    private int lej;
    private PorterDuff.Mode mug;
    Rect nf;
    private Bitmap nih;
    private int no;
    private Xfermode oe;
    Rect qam;
    private int qgq;
    private final List<qam> qi;
    private int sh;
    private int wc;
    private int[] xi;

    public static class qam {
        private int nf;
        private final int qam;

        public qam(int r3) {
            this.qam = r3;
            this.nf = 0;
        }

        static /* synthetic */ int qam(qam r3) {
            return r3.nf;
        }

        public void qam() {
            this.nf += this.qam;
        }
    }

    public oe(Context r3) {
        super(r3);
        this.mug = PorterDuff.Mode.DST_IN;
        this.qi = new ArrayList();
        qam();
    }

    private void qam() {
        this.lej = com.bytedance.sdk.component.utils.ev.sh(getContext(), "tt_splash_unlock_image_arrow");
        this.sh = Color.parseColor("#00ffffff");
        this.jdl = Color.parseColor("#ffffffff");
        int r3 = Color.parseColor("#00ffffff");
        this.wc = r3;
        this.no = 10;
        this.qgq = 40;
        this.xi = new int[]{this.sh, this.jdl, r3};
        setLayerType(1, null);
        this.dvi = new Paint(1);
        this.nih = BitmapFactory.decodeResource(getResources(), this.lej);
        this.oe = new PorterDuffXfermode(this.mug);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        r12.drawBitmap(this.nih, this.qam, this.nf, this.dvi);
        r12.save();
        Iterator<qam> r3 = this.qi.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        qam r4 = r3.next();
        this.cd = new LinearGradient(qam.qam(r4), 0.0f, qam.qam(r4) + this.qgq, this.no, this.xi, null, Shader.TileMode.CLAMP);
        this.dvi.setColor(-1);
        this.dvi.setShader(this.cd);
        Canvas r5 = r12;
        r5.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.dvi);
        this.dvi.setShader(null);
        r4.qam();
        if (qam.qam(r4) <= getWidth()) goto L8;
        r3.remove();
    L8:
        r12 = r5;
        goto L4
    L9:
        Canvas r6 = r12;
        this.dvi.setXfermode(this.oe);
        r6.drawBitmap(this.nih, this.qam, this.nf, this.dvi);
        this.dvi.setXfermode(null);
        r6.restore();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (this.nih != null) goto L5;
        return;
    L5:
        this.qam = new Rect(0, 0, this.nih.getWidth(), this.nih.getHeight());
        this.nf = new Rect(0, 0, getWidth(), getHeight());
    }

    public void qam(int r3) {
        this.qi.add(new qam(r3));
        postInvalidate();
    }
}
