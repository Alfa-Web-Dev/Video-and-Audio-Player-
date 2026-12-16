package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.internal.FacebookRequestErrorClassification;
import es.dmoral.toasty.BuildConfig;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2396q6 extends LinearLayout {
    public static String[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public LinearLayout A00;
    public String A01;
    public boolean A02;
    public final int A03;
    public final C0952Hc A04;
    public final C2662uP A05;
    public final C2668uV A06;

    static {
        A07 = new String[]{"ikrAQeZ", "GEbcoUE3g5mmhvDK1accGi9uoxyDpqlb", "IoEeK9dLJSDS9xEhArFsaHxFRkOUOwko", "MRryK7TPTl", "xYvAqelZm4vIlfu7l4YCkPewkt8BGS3e", "XJHoxX8Fkr6J", "", "ZK"};
        A0A = (int) (AbstractC2388px.A02 * 16.0f);
        A0B = (int) (AbstractC2388px.A02 * 32.0f);
        A0C = (int) (AbstractC2388px.A02 * 16.0f);
        A09 = (int) (AbstractC2388px.A02 * 4.0f);
        A08 = (int) (AbstractC2388px.A02 * 72.0f);
    }

    public C2396q6(C2420qU r7) {
        super(C2420qU.A04(r7));
        this.A02 = false;
        this.A01 = "";
        this.A04 = C2420qU.A04(r7);
        this.A05 = new C2662uP(this.A04);
        this.A06 = new C2668uV(this.A04, C2420qU.A02(r7), true, false, true);
        this.A03 = C2420qU.A00(r7);
        this.A02 = C2420qU.A08(r7);
        this.A01 = C2420qU.A05(r7);
        A03(r7);
    }

    public /* synthetic */ C2396q6(C2420qU r3, C0837Cq r4) {
        this(r3);
    }

    private void A00() {
        A01(this.A05, BuildConfig.VERSION_CODE);
        A01(this.A06, 170);
        if (this.A00 == null) goto L6;
        A01(this.A00, FacebookRequestErrorClassification.EC_INVALID_TOKEN);
        return;
    }

    private void A01(View r4, int r5) {
        r4.setTranslationY(r5);
        r4.setScaleY(0.75f);
        r4.setScaleX(0.75f);
        r4.animate().translationYBy(-r5).scaleX(1.0f).scaleY(1.0f).setDuration(300).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(C2420qU r10) {
        if (TextUtils.isEmpty(C2420qU.A06(r10)) == true) goto L20;
        this.A00 = new LinearLayout(getContext());
        this.A00.setGravity(17);
        int r4 = A0C / 2;
        if (this.A02 == false) goto L7;
        r4 = 0;
    L7:
        LinearLayout r3 = this.A00;
        int r5 = A0C;
        int r6 = A0C;
        int marginTop = A0C;
        r3.setPadding(r5, r4, r6, marginTop / 2);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.setMargins(0, r4, 0, 0);
        TextView r8 = new TextView(getContext());
        r8.setTextColor(-1);
        AbstractC2428qc.A0b(r8, false, 16);
        r8.setText(C2420qU.A06(r10));
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, -2);
        ImageView r11 = new ImageView(getContext());
        if (C2420qU.A07(r10) == null) goto L10;
        new AsyncTaskC0886En(r11, this.A04).A04().A07(C2420qU.A07(r10));
    L10:
        int r12 = A0A;
        int marginTop2 = A0A;
        LinearLayout.LayoutParams informativeContainerParams = new LinearLayout.LayoutParams(r12, marginTop2);
        int marginTop3 = A0C;
        informativeContainerParams.setMargins(0, 0, marginTop3 / 2, 0);
        if (this.A02 == false) goto L17;
        C2656uJ r13 = new C2656uJ(getContext(), 0, -1, EnumC2439qn.A0x);
        r13.setLayoutParams(new LinearLayout.LayoutParams(A0B, A0B));
        this.A00.addView(r13);
    L13:
        View r14 = this.A00;
        if (A07[0].length() == 13) goto L19;
        String[] r15 = A07;
        r15[3] = "NcANBdwAoJ";
        r15[7] = "XL";
        addView(r14, r7);
        return;
    L19:
        throw new RuntimeException();
    L17:
        this.A00.addView(r11, informativeContainerParams);
        this.A00.addView(r8, r9);
        GradientDrawable r16 = new GradientDrawable();
        r16.setCornerRadius(100.0f);
        r16.setColor(469762047);
        AbstractC2428qc.A0W(this.A00, r16);
        goto L13
    }

    private void A03(C2420qU r11) {
        AbstractC2428qc.A0O(this.A05, 0);
        this.A05.setRadius(50);
        if (this.A02 == false) goto L12;
        this.A05.setRadius(A09);
    L5:
        new AsyncTaskC0886En(this.A05, this.A04).A04().A07(C2420qU.A03(r11).A01());
        this.A06.A04(C2420qU.A01(r11).A0H(), C2420qU.A03(r11).A03(), null, false, true);
        if (this.A02 == true) goto L10;
        this.A06.getDescriptionTextView().setAlpha(0.8f);
    L8:
        this.A06.setAlignment(17);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        r5.setMargins(0, A0C, 0, A0C / 2);
        View r4 = this.A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(A08, A08);
        addView(r4, titleAndDescriptionParams);
        addView(this.A06, r5);
        A02(r11);
        AbstractC2428qc.A0O(this, -14473425);
        setGravity(17);
        setOrientation(1);
        return;
    L10:
        this.A06.getDescriptionTextView().setText(this.A01);
        goto L8
    L12:
        if (C2420qU.A01(r11).A00() != EnumC1742fJ.A05) goto L14;
        this.A05.setFullCircleCorners(true);
        goto L5
    L14:
        this.A05.setRadius(A09);
        goto L5
    }

    public final void A04(InterfaceC2411qL r4) {
        A00();
        postDelayed(new C0837Cq(this, r4), this.A03);
    }
}
