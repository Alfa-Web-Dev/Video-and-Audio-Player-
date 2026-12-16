package com.facebook.ads.redexgen.X;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1835gp extends Drawable {
    public static String[] A0B;
    public float A00;
    public float A01;
    public ColorStateList A02;
    public ColorStateList A03;
    public PorterDuff.Mode A04;
    public PorterDuffColorFilter A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Rect A09;
    public final RectF A0A;

    static {
        A0B = new String[]{"T9wgumyFZzBjgPRGtDdJxLvchQp6QtpG", "xAIRNqL7iCFb3fPQiKZF3NTrJvk1jHZM", "ZgdHDniCqFTu42359joO0C6Ag3Vf", "B7cBDxdThu3WyyPp08FnAoyqG101l2nd", "DdfMTEhfrXSGZiDoy5ozadnlnRXF", "hm2CCp2b2B9ckvgWvW8I2z4A1orNEdGj", "Fmv", "My1KyA5OUXEJybi78YH1RSZcU6CRiPjd"};
    }

    public C1835gp(ColorStateList r3, float r4) {
        this.A06 = false;
        this.A07 = true;
        this.A04 = PorterDuff.Mode.SRC_IN;
        this.A01 = r4;
        this.A08 = new Paint(5);
        A01(r3);
        this.A0A = new RectF();
        this.A09 = new Rect();
    }

    private PorterDuffColorFilter A00(ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L4;
        if (r4 != null) goto L7;
        return null;
    L7:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L4:
        return null;
    }

    private void A01(ColorStateList r5) {
        if (r5 != null) goto L4;
        r5 = ColorStateList.valueOf(0);
    L4:
        this.A02 = r5;
        this.A08.setColor(this.A02.getColorForState(getState(), this.A02.getDefaultColor()));
    }

    private void A02(Rect r7) {
        if (r7 != null) goto L4;
        r7 = getBounds();
    L4:
        this.A0A.set(r7.left, r7.top, r7.right, r7.bottom);
        this.A09.set(r7);
        if (this.A06 == false) goto L8;
        float r5 = AbstractC1837gr.A01(this.A00, this.A01, this.A07);
        float vInset = AbstractC1837gr.A00(this.A00, this.A01, this.A07);
        this.A09.inset((int) Math.ceil(vInset), (int) Math.ceil(r5));
        this.A0A.set(this.A09);
        return;
    }

    public final float A03() {
        return this.A00;
    }

    public final float A04() {
        return this.A01;
    }

    public final ColorStateList A05() {
        return this.A02;
    }

    public final void A06(float r3) {
        if (r3 != this.A01) goto L5;
        return;
    L5:
        this.A01 = r3;
        A02(null);
        invalidateSelf();
    }

    public final void A07(float r5, boolean r6, boolean r7) {
        if (r5 != this.A00) goto L17;
        boolean r3 = this.A06;
        if (A0B[0].charAt(18) == '8') goto L16;
        String[] r4 = A0B;
        r4[1] = "53dJ9AIfpWgAiYxHMCG9HZc2BFq1OE7v";
        r4[5] = "L0WiXVvsNCgFHVaJqnPv6kv4Mg7dMukq";
        if (r3 != r6) goto L17;
        boolean r8 = this.A07;
        if (A0B[0].charAt(18) == '8') goto L14;
        A0B[6] = "oRFcKwA3BVWliQpK";
        if (r8 != r7) goto L17;
        return;
    L14:
        throw new RuntimeException();
    L16:
        throw new RuntimeException();
    L17:
        this.A00 = r5;
        this.A06 = r6;
        this.A07 = r7;
        A02(null);
        invalidateSelf();
    }

    public final void A08(ColorStateList r3) {
        A01(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r6) {
        Paint r4 = this.A08;
        if (this.A05 != null) goto L5;
    L11:
        boolean r3 = false;
    L7:
        r6.drawRoundRect(this.A0A, this.A01, this.A01, r4);
        if (r3 == false) goto L12;
        r4.setColorFilter(null);
        return;
    L12:
        return;
    L5:
        if (r4.getColorFilter() != null) goto L11;
        r4.setColorFilter(this.A05);
        r3 = true;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline r3) {
        r3.setRoundRect(this.A09, this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (this.A03 == null) goto L7;
        if (this.A03.isStateful() == false) goto L7;
    L12:
        return true;
    L7:
        if (this.A02 == null) goto L11;
        if (this.A02.isStateful() == true) goto L12;
    L11:
        if (super.isStateful() == true) goto L12;
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        A02(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r5) {
        int r3 = this.A02.getColorForState(r5, this.A02.getDefaultColor());
        int newColor = this.A08.getColor();
        if (r3 == newColor) goto L15;
        boolean colorChanged = true;
    L5:
        if (colorChanged == false) goto L8;
        this.A08.setColor(r3);
    L8:
        if (this.A03 != null) goto L10;
    L18:
        return colorChanged;
    L10:
        if (this.A04 == null) goto L18;
        this.A05 = A00(this.A03, this.A04);
        String[] r4 = A0B;
        String r6 = r4[1];
        String r7 = r4[5];
        int r8 = r6.charAt(5);
        int newColor2 = r7.charAt(5);
        if (r8 == newColor2) goto L17;
        String[] r9 = A0B;
        r9[7] = "gw8aJamP4c9IyEoweL2kyhEgHCjeuWPe";
        r9[3] = "K8VP8qVoNq2cy5DWSBLK7jrCKGtgCHwn";
        return true;
    L17:
        throw new RuntimeException();
    L15:
        colorChanged = false;
        goto L5
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
        this.A08.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r3) {
        this.A08.setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r3) {
        this.A03 = r3;
        this.A05 = A00(this.A03, this.A04);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r3) {
        this.A04 = r3;
        this.A05 = A00(this.A03, this.A04);
        invalidateSelf();
    }
}
