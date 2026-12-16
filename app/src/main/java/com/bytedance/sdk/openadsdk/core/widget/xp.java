package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.component.utils.ev;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class xp extends View {
    private Drawable jdl;
    private int lej;
    private final boolean nf;
    private final Path qam;
    private Drawable sh;
    private float wc;

    public xp(Context r3) {
        this(r3, false);
    }

    private void nf() {
        int r3 = getWidth();
        int r4 = getHeight();
        if (this.wc <= 0.0f) goto L8;
        if (r3 <= 0) goto L9;
        if (r4 <= 0) goto L10;
        this.qam.reset();
        this.qam.addRect(new RectF(0.0f, 0.0f, r3 * this.wc, r4), Path.Direction.CCW);
        return;
    L10:
        return;
    L9:
        return;
    }

    private void qam() {
        Context r3 = getContext();
        if (this.nf == false) goto L5;
        String r4 = "tt_star_thick_dark";
    L6:
        this.sh = ev.lej(r3, r4);
        this.jdl = ev.lej(r3, "tt_star");
        return;
    L5:
        r4 = "tt_star_thick";
        goto L6
    }

    @Override // android.view.View
    protected void onDraw(Canvas r6) {
        super.onDraw(r6);
        if (this.lej <= 0) goto L12;
        int r3 = r6.save();
        int r4 = 0;
        int r5 = 0;
    L7:
        if (r5 >= 5) goto L9;
        this.sh.draw(r6);
        r6.translate(this.lej, 0.0f);
        r5 = r5 + 1;
        goto L7
    L9:
        r6.restoreToCount(r3);
        r6.clipPath(this.qam);
    L10:
        if (r4 >= 5) goto L15;
        this.jdl.draw(r6);
        r6.translate(this.lej, 0.0f);
        r4 = r4 + 1;
        goto L10
    L15:
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.lej * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.lej, 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        nf();
    }

    public xp(Context r3, boolean r4) {
        super(r3);
        this.qam = new Path();
        this.nf = r4;
        qam();
    }

    public void qam(double r3, int r5) {
        int r6 = (int) yfq.qam(getContext(), r5, false);
        this.lej = r6;
        this.sh.setBounds(0, 0, r6, r6);
        Drawable r7 = this.jdl;
        int r4 = this.lej;
        r7.setBounds(0, 0, r4, r4);
        this.wc = ((float) r3) / 5.0f;
        nf();
        requestLayout();
    }
}
