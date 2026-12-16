package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class xi extends View {
    private static final int[] qam = null;
    private final Paint jdl;
    private final RectF lej;
    private final RectF nf;
    private int no;
    private int qgq;
    private final ArrayList<qam> sh;
    private final Paint wc;
    private int xi;

    private static final class qam {
        float lej;
        public float nf;
        public Paint qam;
        float sh;

        public qam(Paint r3, float r4, float r5, float r6) {
            this.qam = r3;
            this.nf = r4;
            this.lej = r5;
            this.sh = r6;
        }
    }

    static {
        qam = new int[]{Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    }

    public xi(Context r3) {
        super(r3);
        this.nf = new RectF();
        this.lej = new RectF();
        this.sh = new ArrayList();
        this.wc = new Paint();
        Paint r4 = new Paint();
        this.jdl = r4;
        r4.setColor(Color.parseColor("#D9D9D9"));
    }

    private void qam() {
        if (this.no > 0) goto L5;
        return;
    L5:
        int r3 = (int) (((this.qgq * 1.0f) / 100.0f) * getWidth());
        this.lej.right = Math.max(this.xi, r3);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        RectF r3 = this.nf;
        int r4 = this.no;
        r7.drawRoundRect(r3, r4, r4, this.jdl);
        RectF r5 = this.lej;
        int r6 = this.no;
        r7.drawRoundRect(r5, r6, r6, this.wc);
        int r8 = r7.save();
        r7.translate(this.lej.right - this.xi, 0.0f);
        Iterator<qam> r9 = this.sh.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        qam r10 = r9.next();
        r7.drawCircle(r10.lej, r10.sh, r10.nf, r10.qam);
        goto L4
    L6:
        r7.restoreToCount(r8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r9, int r10, int r11, int r12) {
        super.onSizeChanged(r9, r10, r11, r12);
        int r13 = r10 / 2;
        this.no = r13;
        this.xi = r13 * 5;
        float r3 = r9;
        float r4 = r10;
        this.nf.set(0.0f, 0.0f, r3, r4);
        this.lej.set(0.0f, 0.0f, 0.0f, r4);
        this.wc.setShader(new LinearGradient(0.0f, 0.0f, r3, r4, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, null, Shader.TileMode.CLAMP));
        this.sh.clear();
        float r14 = this.no / 4.0f;
        int[] r15 = qam;
        int r16 = r15.length;
        int r17 = 0;
    L3:
        if (r17 >= r16) goto L5;
        int r5 = r15[r17];
        Paint r6 = new Paint();
        r6.setColor(r5);
        this.sh.add(new qam(r6, this.no / 2.0f, r14, r4 / 2.0f));
        r14 = r14 + ((this.no / 2.0f) * 3.0f);
        r17 = r17 + 1;
        goto L3
    L5:
        qam();
    }

    public void setProgress(int r3) {
        int r4 = this.qgq;
        if (r4 == r3) goto L14;
        if (r3 >= 0) goto L8;
        r3 = 0;
    L10:
        if (r4 != r3) goto L12;
        return;
    L12:
        this.qgq = r3;
        qam();
        return;
    L8:
        if (r3 <= 100) goto L10;
        r3 = 100;
        goto L10
    }
}
