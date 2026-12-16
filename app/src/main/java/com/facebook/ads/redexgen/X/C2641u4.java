package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2641u4 extends RelativeLayout {
    public static String[] A0A;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public Runnable A00;
    public boolean A01;
    public boolean A02;
    public final int A03;
    public final Handler A04;
    public final RelativeLayout A05;
    public final AbstractC1043Ks A06;
    public final C0952Hc A07;
    public final ViewOnClickListenerC0878Ef A08;
    public final boolean A09;

    public static /* synthetic */ void A0A(C2641u4 r3) {
        r3.A05();
    }

    static {
        A0A = new String[]{"lYBQPt5EeQTEHSulRYN1NTPAhA", "I40MXu5BXigJKikdnS1WHl7AtgGUaraI", "TJkToAPSava3jxgCAxOgc43", "b6jpooN9aaYeT3fbo5zsHax1nICsO86o", "Vz6IqOQgJuZbDA7xp8clHkJW5F", "cIt1n5snpHl069sFth8rIFb5omyjxfUK", "voe6OKdtQWorCLkYsZIwA9C", "4LwD5QbhoU6tgLUYecpineqUtQK"};
        A0F = AbstractC2386pv.A0L;
        A0B = AbstractC2386pv.A0V;
        A0C = AbstractC2386pv.A0A;
        A0G = AbstractC2386pv.A06;
        A0E = AbstractC2386pv.A0J;
        A0D = AbstractC2386pv.A09;
    }

    public C2641u4(C0952Hc r3, AbstractC1043Ks r4, ViewOnClickListenerC0878Ef r5, int r6, boolean r7) {
        super(r3);
        this.A01 = false;
        this.A02 = false;
        this.A04 = new Handler(Looper.getMainLooper());
        this.A07 = r3;
        this.A06 = r4;
        this.A08 = r5;
        this.A03 = r6;
        this.A09 = r7;
        this.A05 = A00();
        A0I(getResources().getConfiguration().orientation);
        this.A05.setTranslationY(A0D);
        addView(this.A05);
        A07();
    }

    private RelativeLayout A00() {
        RelativeLayout r4 = new RelativeLayout(this.A07);
        r4.setPadding(AbstractC2386pv.A06, AbstractC2386pv.A06, AbstractC2386pv.A06, AbstractC2386pv.A06);
        AbstractC2428qc.A0Q(r4, -1, A0C);
        r4.setElevation(AbstractC2386pv.A0K);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.setMargins(AbstractC2386pv.A0X, AbstractC2386pv.A01, AbstractC2386pv.A00, AbstractC2386pv.A01);
        if (this.A08 == null) goto L5;
        RelativeLayout.LayoutParams ctaButtonParams = new RelativeLayout.LayoutParams(-2, A0E);
        ctaButtonParams.addRule(11);
        ctaButtonParams.addRule(15);
        r3.addRule(0, this.A08.getId());
        r4.addView(this.A08, ctaButtonParams);
    L5:
        C2662uP r5 = getAppIcon();
        AbstractC2428qc.A0L(r5);
        r4.addView(r5);
        r3.addRule(1, r5.getId());
        RelativeLayout bannerOverlayView = getTitleAndRatings();
        r4.addView(bannerOverlayView, r3);
        return r4;
    }

    public static /* synthetic */ RelativeLayout A01(C2641u4 r3) {
        return r3.A05;
    }

    public static /* synthetic */ C0952Hc A02(C2641u4 r3) {
        return r3.A07;
    }

    public static /* synthetic */ ViewOnClickListenerC0878Ef A03(C2641u4 r3) {
        return r3.A08;
    }

    private void A04() {
        this.A07.A0F().AED();
        this.A05.animate().translationY(A0D).setDuration(300).setListener(new C2640u3(this)).start();
    }

    private void A05() {
        this.A05.animate().translationY(0.0f).setDuration(300).setListener(new C2639u2(this)).start();
    }

    private void A06() {
        if (this.A00 == null) goto L5;
        this.A04.removeCallbacks(this.A00);
        this.A00 = null;
    L5:
        this.A01 = false;
    }

    private void A07() {
        new ViewOnTouchListenerC2436qk(100, 500, this.A07, new C0881Ei(this)).A00(this.A05);
    }

    public static /* synthetic */ void A08(C2641u4 r3) {
        r3.A06();
    }

    public static /* synthetic */ void A09(C2641u4 r3) {
        r3.A04();
    }

    public static /* synthetic */ boolean A0B(C2641u4 r3) {
        return r3.A09;
    }

    public static /* synthetic */ boolean A0C(C2641u4 r3, boolean r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A0D(C2641u4 r3, boolean r4) {
        r3.A01 = r4;
        return r4;
    }

    public final void A0E() {
        this.A00 = new u1(this);
        this.A01 = true;
        this.A04.postDelayed(this.A00, this.A03);
    }

    public final void A0F() {
        A06();
        this.A04.removeCallbacksAndMessages(null);
        if (this.A05 == null) goto L6;
        this.A05.clearAnimation();
        return;
    }

    public final void A0G() {
        A06();
        if (this.A02 == false) goto L5;
        return;
    L5:
        if (this.A05 == null) goto L9;
        this.A05.clearAnimation();
        return;
    }

    public final void A0H() {
        if (this.A02 == false) goto L5;
        return;
    L5:
        if (this.A01 == true) goto L15;
        RelativeLayout r3 = this.A05;
        String[] r4 = A0A;
        String r5 = r4[1];
        String r6 = r4[5];
        if (r5.charAt(17) == r6.charAt(17)) goto L13;
        String[] r7 = A0A;
        r7[1] = "DbEY42Y7TGsFdpMEAM5w8qdCwG9i3YwF";
        r7[5] = "rrBUvKbhRw1HJJafKnpWZgKFED1V1Sxe";
        if (r3 == null) goto L16;
        A0E();
        return;
    L16:
        return;
    L13:
        throw new RuntimeException();
    }

    public final void A0I(int r6) {
        if (r6 != 1) goto L7;
        RelativeLayout.LayoutParams bannerOverlayParams = new RelativeLayout.LayoutParams(-1, A0B);
        bannerOverlayParams.setMargins(AbstractC2386pv.A0A, AbstractC2386pv.A00, AbstractC2386pv.A0A, AbstractC2386pv.A00);
    L5:
        this.A05.setLayoutParams(bannerOverlayParams);
        return;
    L7:
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        bannerOverlayParams = new RelativeLayout.LayoutParams((int) (((double) screenWidth) * 0.5d), A0B);
        goto L5
    }

    private C2662uP getAppIcon() {
        C2662uP r3 = new C2662uP(this.A07);
        AbstractC2428qc.A0O(r3, 0);
        new AsyncTaskC0886En(r3, this.A07).A05(A0F, A0F).A07(this.A06.A35().A01());
        RelativeLayout.LayoutParams iconViewParams = new RelativeLayout.LayoutParams(A0F, A0F);
        iconViewParams.addRule(9);
        r3.setLayoutParams(iconViewParams);
        return r3;
    }

    private LinearLayout getRatingCountAndStar() {
        LinearLayout r6 = new LinearLayout(this.A07);
        r6.setOrientation(0);
        r6.setGravity(16);
        TextView r3 = new TextView(this.A07);
        AbstractC2428qc.A0L(r3);
        r3.setTextColor(this.A06.A31().A01().A07(false));
        r3.setText(this.A06.A32().A0J().A0D());
        r3.setTextSize(13.0f);
        r6.addView(r3);
        C2665uS r5 = new C2665uS(this.A07, ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(A0G, A0G);
        r4.setMargins(AbstractC2386pv.A0K, AbstractC2386pv.A0K, AbstractC2386pv.A0K, AbstractC2386pv.A0K);
        r6.addView(r5, r4);
        return r6;
    }

    private TextView getTitle() {
        TextView r3 = new TextView(this.A07);
        r3.setTextColor(this.A06.A31().A01().A07(false));
        r3.setText(this.A06.A32().A0J().A0H());
        r3.setTextSize(15.0f);
        r3.setMaxLines(1);
        return r3;
    }

    private RelativeLayout getTitleAndRatings() {
        RelativeLayout r5 = new RelativeLayout(this.A07);
        r5.setGravity(16);
        TextView r4 = getTitle();
        AbstractC2428qc.A0L(r4);
        r5.addView(r4);
        LinearLayout r3 = getRatingCountAndStar();
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(3, r4.getId());
        r6.addRule(12);
        r5.addView(r3, r6);
        return r5;
    }
}
