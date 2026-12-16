package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2649uC extends View {
    public static byte[] A0I;
    public static String[] A0J;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public ValueAnimator A05;
    public boolean A06;
    public boolean A07;
    public final float A08;
    public final float A09;
    public final float A0A;
    public final float A0B;
    public final float A0C;
    public final int A0D;
    public final Paint A0E;
    public final Paint A0F;
    public final Paint A0G;
    public final RectF A0H;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        byte[] r3 = {-27, -6, -14, 8, 8, 8, 8, 8, 8};
        String[] r4 = A0J;
        String r5 = r4[6];
        String r6 = r4[5];
        if (r5.charAt(19) == r6.charAt(19)) goto L7;
        A0J[0] = "DreWOAfYMIn4dp";
        A0I = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0J = new String[]{"MXGSYDJIXT53Eu", "rSQjewWzlJJm6mH", "OTLmHCk6V9sRuaMMoAeoEWIA", "xEVpkBxJdMs8Usx", "4HebFghRFBisJMY0sXBOKXuAw8NdoIIk", "XKZ7ELYRKja0tESu6FyTVaQEn2THsruU", "DjhgBtBBpe0Qnsw2vo6CB27u6IJrUzuu", "eG2iyoTD0N1tzC"};
        A05();
    }

    public C2649uC(Context r6, int r7) {
        super(r6);
        this.A01 = 0;
        this.A00 = 0.0f;
        this.A03 = 0;
        this.A02 = 0;
        this.A07 = true;
        this.A0H = new RectF();
        this.A04 = 0;
        this.A06 = false;
        float r3 = AbstractC2388px.A02;
        float density = 3.0f * r3;
        this.A0B = density;
        float density2 = 24.0f * r3;
        this.A09 = density2;
        float density3 = 6.0f * r3;
        this.A08 = density3;
        float density4 = 8.0f * r3;
        this.A0C = density4;
        this.A0A = this.A08 / 2.0f;
        this.A0D = r7;
        A04();
        this.A0G = new Paint(1);
        Paint r4 = this.A0G;
        String r5 = A03(0, 9, 107);
        r4.setColor(Color.parseColor(r5));
        this.A0G.setStyle(Paint.Style.FILL);
        this.A0F = new Paint(1);
        this.A0F.setColor(-1);
        this.A0F.setStyle(Paint.Style.FILL);
        this.A0E = new Paint(1);
        this.A0E.setColor(Color.parseColor(r5));
        this.A0E.setStyle(Paint.Style.FILL);
    }

    private float A00() {
        int r4 = this.A02 - this.A03;
        if (r4 > 0) goto L6;
        return 0.0f;
    L6:
        float r5 = 0.0f;
        if (A0J[2].length() != 24) goto L9;
        A0J[2] = "Y0ZkWaxMT6jt3adZTw52BStx";
        int r3 = this.A03;
    L11:
        int visibleCount = this.A02;
        if (r3 >= visibleCount) goto L22;
        float scale = A01(r3);
        int visibleCount2 = this.A01;
        if (r3 == visibleCount2) goto L16;
        float r6 = this.A0B * 2.0f;
    L19:
        r5 = r5 + (r6 * scale);
        r3 = r3 + 1;
        goto L11
    L16:
        if (this.A06 == false) goto L20;
        r6 = this.A0B * 2.0f;
        goto L19
    L20:
        r6 = this.A09;
        goto L19
    L22:
        int visibleCount3 = r4 - 1;
        float width = visibleCount3;
        return r5 + (width * this.A0C);
    L9:
        throw new RuntimeException();
    }

    private float A01(int r5) {
        if (this.A0D > 5) goto L6;
        return 1.0f;
    L6:
        if (r5 != this.A01) goto L9;
        return 1.0f;
    L9:
        if (r5 != this.A03) goto L14;
        if (this.A03 <= 0) goto L14;
        return 0.6f;
    L14:
        if (r5 == (this.A02 - 1)) goto L16;
    L18:
        return 1.0f;
    L16:
        if (this.A02 >= this.A0D) goto L18;
        return 0.6f;
    }

    public static /* synthetic */ float A02(C2649uC r3, float r4) {
        r3.A00 = r4;
        return r4;
    }

    private void A04() {
        if (this.A0D > 5) goto L7;
        this.A03 = 0;
        this.A02 = this.A0D;
        return;
    L7:
        if (this.A07 == false) goto L24;
        if (this.A01 < this.A02) goto L15;
        int r6 = this.A01 - 5;
        if (A0J[0].length() != 14) goto L13;
        A0J[0] = "kVk1mb97Ae4y6Z";
        this.A03 = r6 + 2;
    L36:
        if (this.A01 < (this.A0D - 3)) goto L38;
        this.A03 = this.A0D - 5;
    L38:
        this.A03 = Math.max(0, this.A03);
        this.A02 = this.A03 + 5;
        if (this.A02 <= this.A0D) goto L45;
        this.A02 = this.A0D;
        String[] r3 = A0J;
        if (r3[6].charAt(19) == r3[5].charAt(19)) goto L44;
        A0J[4] = "J7b6LWOWNr0Bc1GXf6shmLhEJA9JYO0r";
        this.A03 = this.A02 - 5;
        return;
    L44:
        this.A03 = this.A02 - 5;
        return;
    L45:
        return;
    L13:
        throw new RuntimeException();
    L15:
        if (this.A01 != (this.A02 - 1)) goto L36;
        int r7 = this.A02;
        int r8 = this.A0D;
        String[] r4 = A0J;
        if (r4[6].charAt(19) == r4[5].charAt(19)) goto L22;
        String[] r5 = A0J;
        r5[6] = "M5hFB8KfS4APqOoRWAJyy3kSPVToucAF";
        r5[5] = "5ObYjJgOqSTG6ZUTMyE7gnDPrG4xqxW4";
        if (r7 >= r8) goto L36;
        this.A03 = (this.A01 - 5) + 2;
        goto L36
    L22:
        throw new RuntimeException();
    L24:
        if (this.A01 >= this.A03) goto L30;
        this.A03 = this.A01 - 1;
    L27:
        if (this.A01 > 3) goto L38;
        this.A03 = 0;
        goto L38
    L30:
        if (this.A01 != this.A03) goto L27;
        if (this.A03 <= 0) goto L27;
        this.A03 = this.A01 - 1;
        goto L27
    }

    private void A06(Canvas r8, float r9, float r10, float r11) {
        if (this.A06 == false) goto L10;
        float r3 = this.A0B * r11;
        if (A0J[2].length() != 24) goto L7;
        A0J[4] = "gfGE0IVM4IiiunjYNzvlXHeKRmLSnZvo";
        r8.drawCircle(r9 + r3, r10, r3, this.A0F);
        return;
    L7:
        throw new RuntimeException();
    L10:
        float right = this.A09 * r11;
        float top = this.A08 * r11;
        float cornerRadius = this.A0A * r11;
        float width = top / 2.0f;
        float bottom = r10 - width;
        float height = r9 + right;
        float top2 = (top / 2.0f) + r10;
        this.A0H.set(r9, bottom, height, top2);
        r8.drawRoundRect(this.A0H, cornerRadius, cornerRadius, this.A0G);
        float height2 = this.A00;
        if (height2 <= 0.0f) goto L14;
        float height3 = this.A00;
        RectF r4 = this.A0H;
        r4.set(r9, bottom, (height3 * right) + r9, top2);
        r8.drawRoundRect(this.A0H, cornerRadius, cornerRadius, this.A0F);
        return;
    }

    private void A07(Canvas r3, float r4, float r5, float r6) {
        r3.drawCircle(r4, r5, r6, this.A0E);
    }

    public final void A08() {
        A0B();
        this.A00 = 1.0f;
        invalidate();
    }

    public final void A09() {
        if (this.A05 != null) goto L5;
        return;
    L5:
        if (this.A05.isRunning() == false) goto L9;
        this.A05.pause();
        return;
    }

    public final void A0A() {
        if (this.A05 != null) goto L5;
        return;
    L5:
        if (this.A05.isPaused() == false) goto L9;
        this.A05.resume();
        return;
    }

    public final void A0B() {
        if (this.A05 == null) goto L6;
        this.A05.cancel();
        this.A05 = null;
        return;
    }

    public final void A0C(long r3) {
        this.A04 = r3;
        if (this.A05 != null) goto L5;
    L7:
        A0B();
        this.A00 = 0.0f;
        this.A05 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.A05.setDuration(r3);
        this.A05.setInterpolator(new LinearInterpolator());
        this.A05.addUpdateListener(new C2648uB(this));
        this.A05.start();
        return;
    L5:
        if (this.A05.isRunning() == false) goto L7;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r8) {
        super.onDraw(r8);
        if (this.A0D > 0) goto L5;
        return;
    L5:
        float activeWidth = (getWidth() - A00()) / 2.0f;
        float r4 = getHeight() / 2.0f;
        int r3 = this.A03;
    L7:
        if (r3 >= this.A02) goto L17;
        float r5 = A01(r3);
        if (r3 != this.A01) goto L16;
        A06(r8, activeWidth, r4, r5);
        if (this.A06 == false) goto L15;
        float startX = this.A0B * 2.0f;
    L13:
        float totalWidth = this.A0C;
        activeWidth = activeWidth + (totalWidth + (startX * r5));
    L14:
        r3 = r3 + 1;
        goto L7
    L15:
        startX = this.A09;
        goto L13
    L16:
        float startX2 = this.A0B * r5;
        float totalWidth2 = activeWidth + startX2;
        A07(r8, totalWidth2, r4, startX2);
        float totalWidth3 = this.A0C;
        activeWidth = activeWidth + ((startX2 * 2.0f) + totalWidth3);
        goto L14
    }

    public void setCurrentPosition(int r6) {
        if (r6 >= 0) goto L4;
        return;
    L4:
        if (r6 < this.A0D) goto L7;
        return;
    L7:
        if (this.A01 == r6) goto L22;
        A0B();
        boolean r3 = true;
        if (this.A01 != (this.A0D - 1)) goto L18;
        if (r6 != 0) goto L18;
        this.A07 = true;
    L12:
        this.A01 = r6;
        A04();
        if (this.A04 <= 0) goto L16;
        A0C(this.A04);
        return;
    L16:
        invalidate();
        return;
    L18:
        if (r6 <= this.A01) goto L20;
    L19:
        this.A07 = r3;
        goto L12
    L20:
        r3 = false;
        goto L19
    }

    public void setDotsOnlyMode(boolean r3) {
        this.A06 = r3;
        invalidate();
    }
}
