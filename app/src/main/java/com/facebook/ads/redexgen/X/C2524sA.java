package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2524sA extends RelativeLayout {
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public final int A00;
    public final int A01;
    public final C1820ga A02;
    public final C0952Hc A03;
    public final InterfaceC2528sE A04;
    public final boolean A05;

    static {
        A09 = (int) (AbstractC2388px.A02 * 16.0f);
        A0A = (int) (AbstractC2388px.A02 * 8.0f);
        A0D = (int) (AbstractC2388px.A02 * 44.0f);
        A08 = (int) (AbstractC2388px.A02 * 10.0f);
        A07 = A09 - A08;
        A0E = (int) (AbstractC2388px.A02 * 75.0f);
        A0B = (int) (AbstractC2388px.A02 * 25.0f);
        A0F = (int) (AbstractC2388px.A02 * 45.0f);
        A0C = (int) (AbstractC2388px.A02 * 15.0f);
        A06 = (int) (AbstractC2388px.A02 * 16.0f);
    }

    public C2524sA(C2523s9 r11) {
        super(C2523s9.A01(r11));
        this.A03 = C2523s9.A01(r11);
        this.A02 = AbstractC1821gb.A00(this.A03.A02());
        this.A04 = C2523s9.A03(r11);
        if (C2523s9.A09(r11) == false) goto L11;
        int r3 = A0E;
    L5:
        this.A01 = r3;
        if (C2523s9.A09(r11) == false) goto L10;
        int r4 = A0B;
    L8:
        this.A00 = r4;
        this.A05 = C2523s9.A0A(r11);
        setFocusable(true);
        View r8 = A01(r11);
        View r9 = A00(r11);
        View r7 = getFooterView();
        AbstractC2428qc.A0L(r8);
        AbstractC2428qc.A0L(r9);
        AbstractC2428qc.A0L(r7);
        RelativeLayout.LayoutParams contentParams = new RelativeLayout.LayoutParams(-1, -2);
        contentParams.addRule(10);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -1);
        r5.addRule(13);
        r5.addRule(3, r8.getId());
        r5.addRule(2, r7.getId());
        RelativeLayout.LayoutParams footerParams = new RelativeLayout.LayoutParams(-1, -2);
        footerParams.addRule(12);
        footerParams.setMargins(A09, 0, A09, A09);
        addView(r8, contentParams);
        addView(r9, r5);
        addView(r7, footerParams);
        r7.setVisibility(0);
        return;
    L10:
        r4 = A0C;
        goto L8
    L11:
        r3 = A0F;
        goto L5
    }

    public /* synthetic */ C2524sA(C2523s9 r3, ViewOnClickListenerC2521s7 r4) {
        this(r3);
    }

    private View A00(C2523s9 r15) {
        ImageView r13 = new ImageView(getContext());
        r13.setPadding(this.A00, this.A00, this.A00, this.A00);
        r13.setImageBitmap(AbstractC2440qo.A01(C2523s9.A02(r15)));
        r13.setColorFilter(-1);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(this.A01, this.A01);
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(1);
        r3.setColor(C2523s9.A00(r15));
        AbstractC2428qc.A0W(r13, r3);
        r12.gravity = 17;
        r12.setMargins(A09, 0, A09, A09);
        TextView subtitleView = new TextView(getContext());
        AbstractC2428qc.A0b(subtitleView, true, 20);
        subtitleView.setTextColor(-14934495);
        subtitleView.setText(C2523s9.A07(r15));
        subtitleView.setGravity(17);
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-1, -2);
        r9.setMargins(A09, 0, A09, A09);
        TextView titleView = new TextView(getContext());
        AbstractC2428qc.A0b(titleView, false, 16);
        titleView.setTextColor(-10459280);
        titleView.setText(C2523s9.A04(r15));
        titleView.setGravity(17);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -2);
        r4.setMargins(A09, 0, A09, A09);
        LinearLayout r5 = new LinearLayout(getContext());
        r5.setOrientation(1);
        r5.setGravity(17);
        r5.addView(r13, r12);
        r5.addView(subtitleView, r9);
        r5.addView(titleView, r4);
        if (C2523s9.A08(r15) == false) goto L8;
        LinearLayout r6 = new LinearLayout(getContext());
        r6.setOrientation(0);
        r6.setGravity(17);
        if (TextUtils.isEmpty(C2523s9.A05(r15)) == true) goto L7;
        C2662uP r7 = new C2662uP(this.A03);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(A0F, A0F);
        iconParams.setMargins(0, 0, A0A, 0);
        r7.setFullCircleCorners(true);
        new AsyncTaskC0886En(r7, this.A03).A05(A0F, A0F).A07(C2523s9.A05(r15));
        r6.addView(r7, iconParams);
    L7:
        C2530sG r8 = new C2530sG(this.A03);
        r8.setData(C2523s9.A06(r15), EnumC2439qn.A0T);
        r8.setSelected(true);
        r6.addView(r8, new LinearLayout.LayoutParams(-2, -2));
        r5.addView(r6);
    L8:
        return r5;
    }

    private View A01(C2523s9 r8) {
        LinearLayout r6 = new LinearLayout(getContext());
        r6.setOrientation(0);
        if (C2523s9.A0B(r8) == false) goto L5;
        ImageView r5 = new ImageView(getContext());
        r5.setPadding(A08, A08, A08, A08);
        r5.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r5.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0a));
        r5.setOnClickListener(new ViewOnClickListenerC2521s7(this));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(A0D, A0D);
        r4.setMargins(A07, A07, A07, A07);
        r6.addView(r5, r4);
    L5:
        return r6;
    }

    public static /* synthetic */ InterfaceC2528sE A02(C2524sA r3) {
        return r3.A04;
    }

    public static /* synthetic */ boolean A03(C2524sA r3) {
        return r3.A05;
    }

    private View getFooterView() {
        ImageView r7 = new ImageView(getContext());
        r7.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A17));
        r7.setColorFilter(-13272859);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(A06, A06);
        r6.gravity = 17;
        TextView r5 = new TextView(getContext());
        AbstractC2428qc.A0b(r5, false, 16);
        r5.setTextColor(-13272859);
        r5.setPadding(A0A, A0A, A0A, A0A);
        r5.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout r3 = new LinearLayout(getContext());
        r3.setOrientation(0);
        r3.setGravity(17);
        r3.setOnClickListener(new ViewOnClickListenerC2522s8(this));
        r3.addView(r7, r6);
        r3.addView(r5, settingsIconParams);
        return r3;
    }
}
