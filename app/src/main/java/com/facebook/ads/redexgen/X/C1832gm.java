package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1832gm extends FrameLayout {
    public static String[] A07;
    public static final float A08 = 0.0f;
    public static final int A09 = 0;
    public static final InterfaceC1834go A0A = null;
    public static final int[] A0B = null;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final Rect A04;
    public final Rect A05;
    public final InterfaceC1833gn A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C1832gm(Context r10, AttributeSet r11, int r12) {
        super(r10, r11, r12);
        this.A04 = new Rect();
        this.A05 = new Rect();
        this.A06 = new JN(this);
        TypedArray r3 = getContext().obtainStyledAttributes(A0B);
        int r4 = r3.getColor(0, 0);
        r3.recycle();
        Color.colorToHSV(r4, new float[3]);
        ColorStateList r5 = ColorStateList.valueOf(-328966);
        float r8 = 50.0f;
        this.A02 = false;
        this.A03 = true;
        this.A04.left = 0;
        this.A04.top = 0;
        this.A04.right = 0;
        this.A04.bottom = 0;
        if (10.0f <= 50.0f) goto L5;
        r8 = 10.0f;
    L5:
        this.A01 = 0;
        this.A00 = 0;
        A0A.AAu(this.A06, r10, r5, 10.0f, 10.0f, r8);
    }

    static {
        A07 = new String[]{"jVZ1Tu881vaZhMQc7G1YnAdrBZwLOzLZ", "MIZgMzLB91QWfj9gVmnmcTG9oR84Ntwz", "DCbfL76gOTURmFCUeHCsoybhclYkmTay", "EMPd0g2FUYEiLKskd4o9XcZgPaWME7KU", "G2pxhAodnNK6EDlWmu9QTAPYKMlMfLOc", "qEeDuFDfyNwl7ByTckOuFZ9zHyfaVY7D", "VB67ht075LyAy5nhvmM9NplNYlVRYF1n", "i4ARItf07QURagRfhioscqF5iwXVDFyZ"};
        A0B = new int[]{R.attr.colorBackground};
        A08 = Resources.getSystem().getDisplayMetrics().density;
        A09 = (int) (A08 * 1.0f);
        A0A = new JM();
        A0A.AAs();
    }

    public C1832gm(Context r3) {
        this(r3, null);
    }

    public C1832gm(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public static /* synthetic */ void A04(C1832gm r3, int r4, int r5, int r6, int r7) {
        super.setPadding(r4, r5, r6, r7);
    }

    public ColorStateList getCardBackgroundColor() {
        return A0A.A7b(this.A06);
    }

    public float getCardElevation() {
        return A0A.A8W(this.A06);
    }

    public int getContentPaddingBottom() {
        return this.A04.bottom;
    }

    public int getContentPaddingLeft() {
        return this.A04.left;
    }

    public int getContentPaddingRight() {
        return this.A04.right;
    }

    public int getContentPaddingTop() {
        return this.A04.top;
    }

    public float getMaxCardElevation() {
        return A0A.A94(this.A06);
    }

    public boolean getPreventCornerOverlap() {
        return this.A03;
    }

    public float getRadius() {
        return A0A.A9U(this.A06);
    }

    public boolean getUseCompatPadding() {
        return this.A02;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r7, int r8) {
        if ((A0A instanceof JM) == true) goto L16;
        int r5 = View.MeasureSpec.getMode(r7);
        switch(r5) {
            case -2147483648: goto L11;
            case 1073741824: goto L11;
            default: goto L6;
        };
    L6:
        int r4 = View.MeasureSpec.getMode(r8);
        switch(r4) {
            case -2147483648: goto L10;
            case 1073741824: goto L10;
            default: goto L8;
        };
    L8:
        super.onMeasure(r7, r8);
        return;
    L10:
        r8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(A0A.A9A(this.A06)), View.MeasureSpec.getSize(r8)), r4);
        goto L8
    L11:
        double r3 = Math.ceil(A0A.A9B(this.A06));
        if (A07[1].charAt(21) != 'T') goto L14;
        A07[1] = "CoEZjfZf0TpQ2BZBlHTi5T6DWNYutRLI";
        int minWidth = (int) r3;
        r7 = View.MeasureSpec.makeMeasureSpec(Math.max(minWidth, View.MeasureSpec.getSize(r7)), r5);
        goto L6
    L14:
        throw new RuntimeException();
    L16:
        super.onMeasure(r7, r8);
    }

    public void setCardBackgroundColor(int r4) {
        A0A.AKc(this.A06, ColorStateList.valueOf(r4));
    }

    public void setCardBackgroundColor(ColorStateList r3) {
        A0A.AKc(this.A06, r3);
    }

    public void setCardElevation(float r3) {
        A0A.AKi(this.A06, r3);
    }

    public void setMaxCardElevation(float r3) {
        A0A.AKq(this.A06, r3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int r3) {
        this.A00 = r3;
        super.setMinimumHeight(r3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int r3) {
        this.A01 = r3;
        super.setMinimumWidth(r3);
    }

    @Override // android.view.View
    public final void setPadding(int r3, int r4, int r5, int r6) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int r3, int r4, int r5, int r6) {
    }

    public void setPreventCornerOverlap(boolean r4) {
        if (r4 == this.A03) goto L10;
        this.A03 = r4;
        String[] r3 = A07;
        String r5 = r3[5];
        String r6 = r3[2];
        if (r5.charAt(25) == r6.charAt(25)) goto L9;
        String[] r7 = A07;
        r7[5] = "AF11DlndTIGSrqZz8tUh3XTR3YFTmMvs";
        r7[2] = "M7b5sm4OMM6QoyOKa0AwC0c4wRmpSBfx";
        A0A.AGZ(this.A06);
        return;
    L9:
        throw new RuntimeException();
    }

    public void setRadius(float r3) {
        A0A.AL2(this.A06, r3);
    }

    public void setUseCompatPadding(boolean r3) {
        if (this.A02 == r3) goto L6;
        this.A02 = r3;
        A0A.AEQ(this.A06);
        return;
    }
}
