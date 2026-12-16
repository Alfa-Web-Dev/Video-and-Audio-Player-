package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C06896h extends E7 {
    public static String[] A0J;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public static final int A0M = 0;
    public C2504rq A00;
    public InterfaceC2750vp A01;
    public C2280oA A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public RelativeLayout A06;
    public C0822Cb A07;
    public final C0952Hc A08;
    public final BL A09;
    public final BF A0A;
    public final BD A0B;
    public final BB A0C;
    public final B2 A0D;
    public final String A0E;
    public final Paint A0F;
    public final Path A0G;
    public final RectF A0H;
    public final C2690ur A0I;

    static {
        A0J = new String[]{"dJoea1DbFsfm9GTpKIzcXYdmCRfBe4FS", "N1xc2MysRccxXRgwDgHXZSQeh7bFq7uk", "3nDu3mubCrSGPsHb", "SUxuavEQD34fwSKO8hxc7w", "hmAyL1Y1BI3zOyZEMNvfuG", "1nycCDmAbpyAo4RWRzHJ2ixoeiRT", "fh6VcnyoMwgZMcb2oBIx6", "bmD"};
        A0L = (int) (AbstractC2388px.A02 * 0.0f);
        A0M = (int) (AbstractC2388px.A02 * 9.0f);
        A0K = (int) (AbstractC2388px.A02 * 9.0f);
    }

    public C06896h(C2690ur r5, boolean r6, String r7, C0822Cb r8) {
        super(r5, r6);
        this.A0G = new Path();
        this.A0H = new RectF();
        this.A0D = new C06946m(this);
        this.A09 = new C06936l(this);
        this.A0B = new C06926k(this);
        this.A0A = new C06916j(this);
        this.A0C = new C06906i(this);
        this.A0I = r5;
        this.A07 = r8;
        this.A0E = r7;
        this.A08 = r5.A06();
        setGravity(17);
        setPadding(A0L, 0, A0L, A0L);
        AbstractC2428qc.A0O(this, 0);
        setUpView(this.A08);
        this.A0F = new Paint();
        this.A0F.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.A0F.setStyle(Paint.Style.FILL);
        this.A0F.setAlpha(16);
        this.A0F.setAntiAlias(true);
    }

    private void A00() {
        if (this.A0I.A0E() != null) goto L5;
        return;
    L5:
        if (this.A02 == null) goto L11;
        this.A0I.A0E().ABd(this.A02.getSimpleVideoView());
        if (C2205mv.A2M(getContext()) == false) goto L12;
        this.A0I.A0E().A0B(false);
        return;
    L12:
        return;
    }

    private void A01() {
        if (this.A0I.A0E() == null) goto L8;
        this.A0I.A0E().A06();
        if (this.A02 == null) goto L9;
        this.A0I.A0E().ALq(this.A02.getSimpleVideoView());
        return;
    L9:
        return;
    }

    private void A02() {
        if (this.A01 != null) goto L6;
        return;
    L6:
        if (A1t() == true) goto L8;
    L9:
        boolean r3 = A1t();
        String[] r4 = A0J;
        String r5 = r4[3];
        String r6 = r4[4];
        if (r5.length() != r6.length()) goto L12;
        String[] r7 = A0J;
        r7[3] = "whWH7G9NZGoicUCMK8TGye";
        r7[4] = "jQqQ2QRGHP0rmsCqitHuog";
        if (r3 == false) goto L16;
        return;
    L16:
        if (this.A04 == false) goto L20;
    L17:
        this.A01.ADv();
        return;
    L20:
        return;
    L12:
        throw new RuntimeException();
    L8:
        if (this.A05 == true) goto L17;
        goto L9
    }

    private void A03(View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r4.getLayoutParams();
        if (r3 != null) goto L7;
        return;
    L7:
        r3.addRule(13, -1);
        r4.setLayoutParams(r3);
    }

    public static void A04(View r3) {
        r3.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC2428qc.A0L(r3);
    }

    public static /* synthetic */ void A05(C06896h r3) {
        r3.A01();
    }

    public static /* synthetic */ void A06(C06896h r3) {
        r3.A00();
    }

    public static /* synthetic */ void A07(C06896h r3) {
        r3.A02();
    }

    public static /* synthetic */ boolean A08(C06896h r3, boolean r4) {
        r3.A05 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A09(C06896h r3, boolean r4) {
        r3.A04 = r4;
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un
    public final boolean A0H() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un
    public final boolean A1l() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1p() {
        if (A1t() == true) goto L5;
        return;
    L5:
        if (this.A02 == null) goto L9;
        this.A02.A01();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1q() {
        if (A1t() == false) goto L8;
        A1r();
        if (this.A02 == null) goto L9;
        this.A02.A05(EnumC1658dw.A03);
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1r() {
        float r3 = this.A07.A0T().getVolume();
        if (A1t() == true) goto L5;
        return;
    L5:
        if (this.A02 == null) goto L11;
        float newVolume = this.A02.getVolume();
        if (r3 == newVolume) goto L12;
        this.A02.setVolume(r3);
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final boolean A1s() {
        if (A1t() == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A02 == null) goto L10;
        if (this.A02.A06() == false) goto L10;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final boolean A1t() {
        return this.A03;
    }

    public final void A1u(Map<String, String> extraParams) {
        if (this.A02 == null) goto L8;
        this.A02.A02();
        if (A1t() == false) goto L9;
        this.A02.A04(getAdEventManager(), this.A0E, extraParams);
        return;
    L9:
        return;
    }

    public final C2280oA getVideoView() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un, android.view.View
    public final void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas r9) {
        this.A0G.reset();
        this.A0H.set(0.0f, 0.0f, getWidth(), getHeight());
        int r5 = 0;
        int radius = getResources().getConfiguration().orientation;
        boolean r6 = true;
        if (radius != 1) goto L11;
    L4:
        if (r6 == false) goto L6;
        r5 = A0K;
    L6:
        this.A0G.addRoundRect(this.A0H, r5, r5, Path.Direction.CW);
        r9.drawPath(this.A0G, this.A0F);
        RectF r4 = this.A0H;
        int radius2 = A0L;
        float r3 = radius2;
        int r7 = getWidth();
        int radius3 = A0L;
        float r8 = r7 - radius3;
        int r10 = getHeight();
        int radius4 = A0L;
        r4.set(r3, 0.0f, r8, r10 - radius4);
        if (r6 == false) goto L9;
        r5 = A0M;
    L9:
        this.A0G.addRoundRect(this.A0H, r5, r5, Path.Direction.CW);
        r9.clipPath(this.A0G);
        super.onDraw(r9);
        return;
    L11:
        r6 = false;
        goto L4
    }

    public void setCTAInfo(C1748fP r3, Map<String, String> extraData) {
        getCtaButton().setCta(r3, this.A0E, extraData);
    }

    public void setImageUrl(String r4) {
        if (this.A00 == null) goto L6;
        this.A00.setVisibility(0);
        new AsyncTaskC0886En(this.A00, this.A08).A04().A06(new C0875Ec(this, null)).A07(r4);
    L6:
        if (this.A02 == null) goto L9;
        this.A02.setVisibility(8);
        return;
    }

    public void setIsVideo(boolean r3) {
        this.A03 = r3;
    }

    public void setOnAssetsLoadedListener(InterfaceC2750vp r3) {
        this.A01 = r3;
    }

    public void setUpImageView(C0952Hc r4) {
        this.A00 = new C2504rq(r4);
        if (C2205mv.A1J(r4) == false) goto L5;
        AbstractC2623tl.A00(this.A00, C2205mv.A1K(r4), new ViewOnClickListenerC2654uH(this));
    L5:
        A04(this.A00);
    }

    public void setUpMediaContainer(C0952Hc r3) {
        this.A06 = new RelativeLayout(r3);
        A04(this.A06);
        if (this.A00 == null) goto L6;
        this.A06.addView(this.A00);
        A03(this.A00);
    L6:
        if (this.A02 == null) goto L8;
        this.A06.addView(this.A02);
        A03(this.A02);
    L8:
        addView(this.A06);
    }

    public void setUpVideoView(C0952Hc r4) {
        this.A02 = new C2280oA(r4, new C2234nO(this.A0E, getAdEventManager()));
        if (C2205mv.A1L(r4) == false) goto L5;
        AbstractC2623tl.A00(this.A02, C2205mv.A1M(r4), new ViewOnClickListenerC2655uI(this));
    L5:
        A04(this.A02);
    }

    private void setUpView(C0952Hc r3) {
        setUpImageView(r3);
        setUpVideoView(r3);
        setUpMediaContainer(r3);
    }

    public void setVideoPlaceholderUrl(String r3) {
        if (this.A02 == null) goto L6;
        this.A02.setPlaceholderUrl(r3);
        return;
    }

    public void setVideoUrl(String r6) {
        if (this.A00 == null) goto L8;
        C2504rq r4 = this.A00;
        if (A0J[5].length() == 10) goto L12;
        A0J[2] = "s54OOOYMcUndmM7F";
        r4.setVisibility(8);
        goto L8
    L12:
        throw new RuntimeException();
    L8:
        if (this.A02 == null) goto L13;
        this.A02.setVisibility(0);
        this.A02.setVideoURI(r6);
        this.A02.A03(this.A0D);
        this.A02.A03(this.A09);
        this.A02.A03(this.A0B);
        this.A02.A03(this.A0A);
        this.A02.A03(this.A0C);
        return;
    }
}
