package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2470rI extends View {
    public int A00;
    public Paint A01;
    public Paint A02;
    public Paint A03;
    public boolean A04;

    public C2470rI(C0952Hc r3) {
        this(r3, 60, true);
    }

    public C2470rI(C0952Hc r4, int r5, boolean r6) {
        super(r4);
        this.A00 = r5;
        this.A04 = r6;
        if (r6 == false) goto L6;
        this.A02 = new Paint();
        this.A02.setColor(-3355444);
        this.A02.setStyle(Paint.Style.STROKE);
        this.A02.setStrokeWidth(3.0f);
        this.A02.setAntiAlias(true);
        this.A01 = new Paint();
        this.A01.setColor(-1287371708);
        this.A01.setStyle(Paint.Style.FILL);
        this.A01.setAntiAlias(true);
        this.A03 = new Paint();
        this.A03.setColor(-1);
        this.A03.setStyle(Paint.Style.STROKE);
        this.A03.setStrokeWidth(6.0f);
        this.A03.setAntiAlias(true);
        return;
    }

    public RelativeLayout.LayoutParams getDefaultLayoutParams() {
        float r3 = AbstractC2388px.A02;
        float density = this.A00;
        int r4 = (int) (density * r3);
        float density2 = this.A00;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r4, (int) (density2 * r3));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r15) {
        if (this.A04 == false) goto L5;
        r15.isHardwareAccelerated();
        int r7 = Math.min(r15.getWidth(), r15.getHeight());
        int r6 = r7 / 2;
        int r5 = r7 / 2;
        int edgeLength = r6 * 2;
        int r4 = edgeLength / 3;
        r15.drawCircle(r6, r5, r4, this.A02);
        int edgeLength2 = r4 - 2;
        r15.drawCircle(r6, r5, edgeLength2, this.A01);
        int centerY = r7 / 3;
        int centerX = r7 / 3;
        int edgeLength3 = centerY * 2;
        float r11 = edgeLength3;
        int edgeLength4 = centerX * 2;
        r15.drawLine(centerY, centerX, r11, edgeLength4, this.A03);
        int edgeLength5 = centerY * 2;
        int edgeLength6 = centerX * 2;
        r15.drawLine(edgeLength5, centerX, centerY, edgeLength6, this.A03);
    L5:
        super.onDraw(r15);
    }
}
