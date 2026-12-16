package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0916Fs extends AbstractC2454r2 {
    public static byte[] A08;
    public static String[] A09;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final Integer A0D = null;
    public static final Integer A0E = null;
    public int A00;
    public InterfaceC2458r6 A01;
    public float A02;
    public InterfaceC2453r1 A03;
    public boolean A04;
    public final C0952Hc A05;
    public final C2457r5 A06;
    public final EnumC2459r7 A07;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        byte[] r3 = {-45, -4, -1, 3, -11, -80, -47, -12};
        String[] r4 = A09;
        String r5 = r4[1];
        String r6 = r4[7];
        if (r5.length() == r6.length()) goto L7;
        String[] r7 = A09;
        r7[3] = "sqYCvA8pn8g2TbloiqTXisT5";
        r7[2] = "WEhCQwebYdqhiJb";
        A08 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A09 = new String[]{"uIXLqHhvGmjoGPJG9cBAQ", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "8fRs1qjLH6XqoJn", "ci1q4QA001tVQ4Bl77EpjAjT", "gnmz4UsmoKc1Cn9NoCgGi2hw8zGBmAqZ", "bulj7p0JKKQ3", "H4XX9R6gSHKjlrWA9juc7", "pLP29u1F8mwA8paWdS0YJJRl9a"};
        A07();
        A0A = AbstractC2386pv.A0D;
        A0C = AbstractC2386pv.A0J;
        A0B = (int) (((double) A0C) / 2.0d);
        A0D = 855638016;
        A0E = null;
    }

    public C0916Fs(C0952Hc r6, EnumC2459r7 r7, AbstractC1043Ks r8, int r9, InterfaceC2458r6 r10) {
        super(r6);
        this.A00 = 0;
        this.A04 = true;
        this.A05 = r6;
        this.A07 = r7;
        this.A01 = r10;
        A04();
        this.A06 = new C2457r5(this.A05, r8, this.A07, r9);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        r4.gravity = 48;
        this.A06.setContentDescription(A03(0, 8, 68));
        this.A06.setOnClickListener(new ViewOnClickListenerC2456r4(this));
        addView(this.A06, r4);
        A06();
    }

    public static /* synthetic */ int A00() {
        return A0B;
    }

    public static /* synthetic */ Integer A01() {
        return A0D;
    }

    public static /* synthetic */ Integer A02() {
        return A0E;
    }

    private void A04() {
        View r3 = new View(this.A05);
        r3.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(r3);
    }

    private void A05() {
        Rect r3 = getRequestedMargins();
        if (this.A01 == null) goto L7;
        if (r3 == null) goto L8;
        this.A01.AFd(getToolbarHeight());
        return;
    L8:
        return;
    }

    private void A06() {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2455r3(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final void A09() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final void A0A() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final void A0B() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final void A0C(float r3, int r4) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final void A0D(C1746fN r3, boolean r4) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public final boolean A0E() {
        return false;
    }

    public final /* synthetic */ WindowInsets A0F(View r3, WindowInsets r4) {
        DisplayCutout cutout = r4.getDisplayCutout();
        if (cutout == null) goto L7;
        int cutoutInsetTop = cutout.getSafeInsetTop();
        if (cutoutInsetTop == this.A00) goto L7;
        this.A00 = cutoutInsetTop;
        A05();
    L7:
        return r4;
    }

    public final void A0G() {
        if (this.A03 != null) goto L5;
        return;
    L5:
        if (this.A04 == false) goto L9;
        this.A03.ADh(this);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public Rect getRequestedMargins() {
        if (getResources().getConfiguration().orientation != 1) goto L7;
        int r3 = AbstractC2386pv.A0x;
        int r4 = AbstractC2386pv.A0f;
        int orientation = this.A00;
        return new Rect(r3, r4 + orientation, 0, 0);
    L7:
        return new Rect(AbstractC2386pv.A0x, AbstractC2386pv.A0y, 0, 0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public int getToolbarActionMode() {
        return this.A06.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public int getToolbarHeight() {
        if (this.A07 == EnumC2459r7.A07) goto L5;
        return 0;
    L5:
        if (getResources().getConfiguration().orientation != 1) goto L8;
        int r3 = this.A00;
        int orientation = A0C;
        int r4 = r3 + orientation;
        int orientation2 = AbstractC2386pv.A0f;
        return r4 + (orientation2 * 2);
    L8:
        int r5 = A0C;
        int orientation3 = AbstractC2386pv.A0y;
        int r6 = r5 + (orientation3 * 2);
        if (A09[4].charAt(1) == 'I') goto L13;
        A09[5] = "CxDDHTLRgfwS";
        return r6;
    L13:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public InterfaceC2453r1 getToolbarListener() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A05();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setAdReportingVisible(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setCTAClickListener(View.OnClickListener r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setCTAClickListener(ViewOnClickListenerC0878Ef r3) {
    }

    private void setClickable(float r3) {
        if (r3 > 0.0f) goto L5;
    L6:
        boolean r4 = true;
    L7:
        this.A04 = r4;
        return;
    L5:
        if (C2205mv.A18(this.A05) == true) goto L6;
        r4 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setFullscreen(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setPageDetails(C1758fZ r3, String r4, int r5, C1767fi r6) {
        this.A02 = r5 * 1000;
        setClickable(this.A02);
        this.A06.A0A(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setPageDetailsVisible(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgress(float r4) {
        float r5 = (r4 / 100.0f) * this.A02;
        float remainingMs = 0.0f;
        if ((this.A02 - r5) <= 0.0f) goto L5;
        float remainingMs2 = this.A02;
        remainingMs = remainingMs2 - r5;
    L5:
        this.A06.A0B(remainingMs);
        setClickable(remainingMs);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgressClickListener(View.OnClickListener r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgressImage(EnumC2439qn r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgressImmediate(float r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgressSpinnerInvisible(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setToolbarActionMessage(String r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setToolbarActionMode(int r3) {
        this.A06.A0C(r3);
        if (r3 != 0) goto L6;
        setProgress(100.0f);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setToolbarListener(InterfaceC2453r1 r3) {
        this.A03 = r3;
    }
}
