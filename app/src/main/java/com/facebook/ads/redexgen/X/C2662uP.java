package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2662uP extends ImageView {
    public static final int A04 = 0;
    public static final float[] A05 = null;
    public boolean A00;
    public float[] A01;
    public final Path A02;
    public final RectF A03;

    static {
        A04 = (int) (AbstractC2388px.A02 * 8.0f);
        A05 = new float[]{A04, A04, A04, A04, A04, A04, A04, A04};
    }

    public C2662uP(C0952Hc r3) {
        super(r3);
        this.A01 = A05;
        this.A00 = false;
        this.A02 = new Path();
        this.A03 = new RectF();
    }

    private float[] getRadiiForCircularImage() {
        int radiusForCircle = Math.min(getWidth(), getHeight()) / 2;
        return new float[]{radiusForCircle, radiusForCircle, radiusForCircle, radiusForCircle, radiusForCircle, radiusForCircle, radiusForCircle, radiusForCircle};
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas r5) {
        this.A03.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A02.reset();
        if (this.A00 == false) goto L7;
        float[] r3 = getRadiiForCircularImage();
    L5:
        this.A02.addRoundRect(this.A03, r3, Path.Direction.CW);
        r5.clipPath(this.A02);
        super.onDraw(r5);
        return;
    L7:
        r3 = this.A01;
        goto L5
    }

    public void setFullCircleCorners(boolean r3) {
        this.A00 = r3;
    }

    public void setRadius(int r11) {
        int densityAdjustedRadius = (int) (r11 * AbstractC2388px.A02);
        this.A01 = new float[]{densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius, densityAdjustedRadius};
    }

    public void setRadius(float[] r3) {
        if (r3 == null) goto L5;
        this.A01 = r3;
        return;
    L5:
        this.A01 = A05;
    }
}
