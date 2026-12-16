package com.facebook.ads.redexgen.X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2650uD extends View {
    public static byte[] A0F;
    public static String[] A0G;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public ObjectAnimator A04;
    public Bitmap A05;
    public boolean A06;
    public final float A07;
    public final float A08;
    public final Paint A09;
    public final Paint A0A;
    public final Paint A0B;
    public final Paint A0C;
    public final RectF A0D;
    public final RectF A0E;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0F, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0F = new byte[]{84, 86, 75, 67, 86, 65, 87, 87};
    }

    static {
        A0G = new String[]{"Nbc6Jmo5XxwoSf0WsC4pNUwvbxxmeuzU", "Es2t6BS2", "WUgCzt6qD3CB9cjx4HsVq0Jqaz41VBuo", "hkZRo5NTzxOFCAK6tj2hPIlun6a", "TTjuir0T4YhatH37Odlm7BF", "mNho4RFDELoa", "9llBB27OMv3OwRnb05oM", "XnRgJ28VorNH"};
        A01();
        A0H = (int) (AbstractC2388px.A02 * 5.0f);
        A0I = (int) (AbstractC2388px.A02 * 4.0f);
        A0J = (int) (AbstractC2388px.A02 * 10.0f);
    }

    public C2650uD(C0952Hc r5, boolean r6) {
        super(r5);
        this.A08 = Resources.getSystem().getDisplayMetrics().density * 3.0f;
        this.A07 = Resources.getSystem().getDisplayMetrics().density * 2.0f;
        this.A02 = A0J;
        this.A00 = 0.0f;
        this.A04 = null;
        this.A03 = -1;
        this.A06 = r6;
        this.A0D = new RectF();
        this.A0E = new RectF();
        this.A09 = new Paint(1);
        this.A09.setStyle(Paint.Style.STROKE);
        Paint r3 = this.A09;
        if (this.A06 == true) goto L15;
        float r4 = this.A08;
    L5:
        r3.setStrokeWidth(r4);
        this.A0A = new Paint(1);
        this.A0A.setStyle(Paint.Style.STROKE);
        Paint r7 = this.A0A;
        if (this.A06 == true) goto L14;
        float r8 = this.A08;
    L8:
        r7.setStrokeWidth(r8);
        this.A0B = new Paint(1);
        this.A0C = new Paint();
        this.A0C.setAntiAlias(true);
        this.A0C.setColor(-1);
        this.A0C.setTextSize(A0J);
        if (this.A06 == true) goto L13;
        int r9 = A0H;
    L11:
        this.A01 = r9;
        return;
    L13:
        r9 = A0I;
        goto L11
    L14:
        r8 = this.A07;
        goto L8
    L15:
        r4 = this.A07;
        goto L5
    }

    public final void A02() {
        if (this.A04 != null) goto L5;
        return;
    L5:
        if (this.A04.isRunning() == false) goto L9;
        this.A04.pause();
        return;
    }

    public final void A03() {
        if (this.A04 != null) goto L5;
        return;
    L5:
        if (this.A04.isPaused() == false) goto L9;
        this.A04.resume();
        return;
    }

    public final void A04(float r3, int r4) {
        this.A03 = r4;
        setProgressWithAnimation(r3);
    }

    public final void A05(int r5, int r6, int r7, boolean r8) {
        this.A09.setColor(r5);
        this.A0A.setColor(r6);
        if (r8 == false) goto L6;
        this.A0B.setColorFilter(new PorterDuffColorFilter(AbstractC1843gx.A02(r6, r7), PorterDuff.Mode.SRC_ATOP));
        return;
    }

    @Override // android.view.View
    public final void clearAnimation() {
        if (this.A04 == null) goto L10;
        ObjectAnimator r3 = this.A04;
        if (A0G[4].length() == 15) goto L9;
        A0G[0] = "vMfsJaJNlQJ6eTU2cMKDLU2YSzRmfzEH";
        r3.cancel();
        this.A04 = null;
        return;
    L9:
        throw new RuntimeException();
    }

    public int getCountdownTextSizeForTesting() {
        return (int) this.A0C.getTextSize();
    }

    public float getProgress() {
        return this.A00;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r13) {
        super.onDraw(r13);
        r13.drawArc(this.A0D, 0.0f, 360.0f, false, this.A09);
        r13.drawArc(this.A0D, -90.0f, ((100.0f - this.A00) * 360.0f) / 100.0f, false, this.A0A);
        if (this.A05 == null) goto L6;
        r13.drawBitmap(this.A05, new Rect(0, 0, this.A05.getWidth(), this.A05.getHeight()), this.A0E, this.A0B);
    L6:
        if (this.A03 < 0) goto L9;
        String r4 = this.A03 + A00(0, 0, 32);
        float r3 = this.A0D.left;
        float r5 = this.A0D.right;
        float sweepAngle = this.A0D.left;
        float centerY = r3 + ((r5 - sweepAngle) / 2.0f);
        float centerX = this.A0D.top;
        float r6 = this.A0D.bottom;
        float sweepAngle2 = this.A0D.top;
        float centerX2 = centerX + ((r6 - sweepAngle2) / 2.0f);
        Paint.FontMetrics r7 = this.A0C.getFontMetrics();
        float r8 = r7.ascent;
        float sweepAngle3 = r7.descent;
        float centerX3 = centerX2 - ((r8 + sweepAngle3) / 2.0f);
        float sweepAngle4 = this.A0C.measureText(r4);
        r13.drawText(r4, centerY - (sweepAngle4 / 2.0f), centerX3, this.A0C);
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r10, int r11) {
        int r8 = Math.min(getDefaultSize(getSuggestedMinimumHeight(), r11), getDefaultSize(getSuggestedMinimumWidth(), r10));
        setMeasuredDimension(r8, r8);
        if (this.A06 == true) goto L7;
        float r7 = this.A08;
    L5:
        RectF r5 = this.A0D;
        int min = getPaddingLeft();
        float r4 = ((r7 / 2.0f) + 0.0f) + min;
        int min2 = getPaddingTop();
        float r3 = ((r7 / 2.0f) + 0.0f) + min2;
        int min3 = getPaddingRight();
        float r6 = (r8 - (r7 / 2.0f)) - min3;
        float strokeWidth = r8;
        int min4 = getPaddingBottom();
        r5.set(r4, r3, r6, (strokeWidth - (r7 / 2.0f)) - min4);
        int r9 = this.A01;
        RectF r12 = this.A0E;
        float r13 = this.A0D.left + r9;
        float r14 = this.A0D.top + r9;
        float r15 = this.A0D.right - r9;
        float strokeWidth2 = this.A0D.bottom;
        r12.set(r13, r14, r15, strokeWidth2 - r9);
        return;
    L7:
        r7 = this.A07;
        goto L5
    }

    public void setCountdownTextSize(int r3) {
        this.A02 = r3;
        this.A0C.setTextSize(this.A02);
        invalidate();
    }

    public void setImage(EnumC2439qn r3) {
        if (r3 != null) goto L6;
        Bitmap r4 = null;
    L4:
        this.A05 = r4;
        invalidate();
        return;
    L6:
        r4 = AbstractC2440qo.A01(r3);
        goto L4
    }

    public void setImagePadding(int r3) {
        this.A01 = r3;
        invalidate();
    }

    public void setProgress(float r3) {
        this.A00 = Math.min(r3, 100.0f);
        postInvalidate();
    }

    public void setProgressWithAnimation(float r5) {
        if (this.A04 == null) goto L5;
        this.A04.cancel();
    L5:
        this.A04 = ObjectAnimator.ofFloat(this, A00(0, 8, 116), new float[]{r5});
        this.A04.setDuration(400);
        this.A04.setInterpolator(new LinearInterpolator());
        this.A04.start();
    }
}
