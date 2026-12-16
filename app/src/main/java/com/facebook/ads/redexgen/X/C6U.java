package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C6U extends E7 implements InterfaceC2381pq {
    public static byte[] A0L;
    public static String[] A0M;
    public static final int A0N = 0;
    public static final int A0O = 0;
    public static final int A0P = 0;
    public RelativeLayout A00;
    public C2504rq A01;

    @Nullable
    public InterfaceC2750vp A02;
    public C0822Cb A03;
    public C2280oA A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Path A09;
    public final RectF A0A;
    public final C0952Hc A0B;
    public final C2383ps A0C;
    public final InterfaceC2461r9 A0D;
    public final C2690ur A0E;
    public final BL A0F;
    public final BF A0G;
    public final BD A0H;
    public final BB A0I;
    public final B2 A0J;
    public final String A0K;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0L, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0L = new byte[]{34, 32, 49, 46, 52, 50, 36, 43, 30, 34, 32, 49, 35};
    }

    public abstract void A1v(C0952Hc r3);

    static {
        A0M = new String[]{"ZJd3r9AhG0a", "i1M", "myOt", "scTs", "x2qjzjwt5KjNEBlbZiSy7b60v5gMv07i", "l9mbaUlHikXHnlqbzXlarwn", "RgzjkxP8tSu3AToRYAuzqOa1HsgYA", "48ukShptsWaLS3SUfEjE876"};
        A03();
        A0O = (int) (AbstractC2388px.A02 * 1.0f);
        A0P = (int) (AbstractC2388px.A02 * 4.0f);
        A0N = (int) (AbstractC2388px.A02 * 6.0f);
    }

    public C6U(C2690ur r5, boolean r6, String r7, C0822Cb r8) {
        super(r5, r6);
        this.A09 = new Path();
        this.A0A = new RectF();
        this.A0J = new C6Z(this);
        this.A0F = new C6Y(this);
        this.A0H = new C6X(this);
        this.A0G = new C6W(this);
        this.A0I = new C6V(this);
        this.A0D = r5.A0C();
        this.A0E = r5;
        this.A03 = r8;
        this.A0K = r7;
        this.A0B = r5.A06();
        this.A0C = C2383ps.A00(r5.A06(), r5.A05(), this);
        setGravity(17);
        setPadding(A0O, 0, A0O, A0O);
        AbstractC2428qc.A0O(this, 0);
        setUpView(this.A0B);
        this.A08 = new Paint();
        this.A08.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.A08.setStyle(Paint.Style.FILL);
        this.A08.setAlpha(16);
        this.A08.setAntiAlias(true);
    }

    public static /* synthetic */ C0822Cb A00(C6U r3) {
        return r3.A03;
    }

    private void A02() {
        if (this.A02 != null) goto L6;
        return;
    L6:
        if (A1t() == false) goto L10;
        if (this.A07 == false) goto L10;
    L13:
        this.A02.ADv();
        return;
    L10:
        if (A1t() == false) goto L12;
        return;
    L12:
        if (this.A06 == true) goto L13;
    }

    private void A04(View r4) {
        r4.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC2428qc.A0L(r4);
    }

    public static /* synthetic */ void A05(C6U r3) {
        r3.A02();
    }

    public static /* synthetic */ boolean A06(C6U r3, boolean r4) {
        r3.A07 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A07(C6U r3, boolean r4) {
        r3.A06 = r4;
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un
    public boolean A0H() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un
    public final void A1V() {
        super.A1V();
        this.A0C.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2686un
    public final boolean A1l() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1p() {
        if (A1t() == false) goto L6;
        this.A04.A01();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1q() {
        if (A1t() == false) goto L6;
        A1r();
        this.A04.A05(EnumC1658dw.A03);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final void A1r() {
        float r3 = this.A03.A0T().getVolume();
        if (A1t() == false) goto L8;
        float newVolume = this.A04.getVolume();
        if (r3 == newVolume) goto L9;
        this.A04.setVolume(r3);
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final boolean A1s() {
        if (A1t() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A04.A06() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.E7
    public final boolean A1t() {
        return this.A05;
    }

    public final /* synthetic */ void A1u(View r5) {
        getCtaButton().A0E(A01(0, 13, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
    }

    public final void A1w(Map<String, String> extraParams) {
        this.A04.A02();
        if (A1t() == false) goto L6;
        this.A04.A04(getAdEventManager(), this.A0K, extraParams);
        return;
    }

    public final RelativeLayout getMediaContainer() {
        return this.A00;
    }

    public final C2280oA getVideoView() {
        return this.A04;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r7) {
        this.A09.reset();
        this.A0A.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A09.addRoundRect(this.A0A, A0N, A0N, Path.Direction.CW);
        r7.drawPath(this.A09, this.A08);
        this.A0A.set(A0O, 0.0f, getWidth() - A0O, getHeight() - A0O);
        this.A09.addRoundRect(this.A0A, A0P, A0P, Path.Direction.CW);
        r7.clipPath(this.A09);
        super.onDraw(r7);
    }

    public void setAdTitleAndDescription(String r7, String r8) {
        getTitleDescContainer().A04(r7, r8, null, true, false);
    }

    public void setCTAInfo(C1748fP r3, Map<String, String> extraData) {
        getCtaButton().setCta(r3, this.A0K, extraData);
    }

    public void setImageUrl(String r4) {
        this.A01.setVisibility(0);
        this.A04.setVisibility(8);
        new AsyncTaskC0886En(this.A01, this.A0B).A04().A06(new E6(this, null)).A07(r4);
    }

    public void setIsVideo(boolean r3) {
        this.A05 = r3;
    }

    public void setOnAssetsLoadedListener(InterfaceC2750vp r3) {
        this.A02 = r3;
    }

    public void setUpImageView(C0952Hc r4) {
        this.A01 = new C2504rq(r4);
        if (C2205mv.A1J(r4) == false) goto L5;
        AbstractC2623tl.A00(this.A01, C2205mv.A1K(r4), new ViewOnClickListenerC2756vv(this));
    L5:
        A04(this.A01);
    }

    public void setUpMediaContainer(C0952Hc r4) {
        this.A00 = new RelativeLayout(r4);
        A04(this.A00);
        C2382pr r3 = this.A0C.A02(this.A0E.A05());
        this.A0E.A06().A0H().A00(r3.A01);
        if (this.A0E.A05().A2O() == false) goto L9;
        if (C2205mv.A2z(this.A0B) == false) goto L9;
        this.A00.setOnClickListener(new ViewOnClickListenerC2755vu(this));
        return;
    L9:
        if (r3.A00 == false) goto L11;
        this.A00.setOnClickListener(new ViewOnClickListenerC2754vt(this));
        return;
    }

    public void setUpVideoView(C0952Hc r4) {
        this.A04 = new C2280oA(r4, new C2234nO(this.A0K, getAdEventManager()));
        if (C2205mv.A1L(r4) == false) goto L5;
        AbstractC2623tl.A00(this.A04, C2205mv.A1M(r4), new ViewOnClickListenerC2757vw(this));
    L5:
        A04(this.A04);
        String[] r3 = A0M;
        String r5 = r3[5];
        String r6 = r3[7];
        if (r5.length() != r6.length()) goto L8;
        A0M[4] = "V2iAUpZbaEbKk91ZDPvMgym9lCZNc3yl";
        return;
    L8:
        throw new RuntimeException();
    }

    private void setUpView(C0952Hc r3) {
        setUpImageView(r3);
        setUpVideoView(r3);
        setUpMediaContainer(r3);
        this.A00.addView(this.A01);
        this.A00.addView(this.A04);
        A1v(r3);
    }

    public void setVideoPlaceholderUrl(String r3) {
        this.A04.setPlaceholderUrl(r3);
    }

    public void setVideoUrl(String r3) {
        this.A01.setVisibility(8);
        this.A04.setVisibility(0);
        this.A04.setVideoURI(r3);
        this.A04.A03(this.A0J);
        this.A04.A03(this.A0F);
        this.A04.A03(this.A0H);
        this.A04.A03(this.A0G);
        this.A04.A03(this.A0I);
    }
}
