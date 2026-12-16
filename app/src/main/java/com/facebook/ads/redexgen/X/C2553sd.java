package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2553sd extends LinearLayout {
    public final Handler A00;
    public final ImageView A01;
    public final ImageView A02;
    public final C1758fZ A03;
    public final C1820ga A04;
    public final C0952Hc A05;
    public final C2234nO A06;
    public final InterfaceC2461r9 A07;
    public final Runnable A08;
    public final String A09;

    public C2553sd(C0952Hc r3, AbstractC1043Ks r4, C2234nO r5, InterfaceC2461r9 r6) {
        super(r3);
        this.A00 = new Handler(Looper.getMainLooper());
        this.A08 = new RunnableC2551sb(this);
        this.A05 = r3;
        this.A09 = r4.A37();
        this.A03 = r4.A35();
        this.A07 = r6;
        this.A06 = r5;
        this.A04 = AbstractC1821gb.A00(r3.A02());
        this.A01 = A01(EnumC2439qn.A0C, 1104);
        addView(this.A01);
        this.A02 = A01(EnumC2439qn.A0D, 1105);
        addView(this.A02);
        A07(8);
        setOnClickListener(new ViewOnClickListenerC2552sc(this));
    }

    public static /* synthetic */ Handler A00(C2553sd r3) {
        return r3.A00;
    }

    private final ImageView A01(EnumC2439qn r4, int r5) {
        ImageView r3 = new ImageView(this.A05);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r3.setImageBitmap(AbstractC2440qo.A01(r4));
        AbstractC2428qc.A0H(r5, r3);
        return r3;
    }

    public static /* synthetic */ ImageView A02(C2553sd r3) {
        return r3.A02;
    }

    public static /* synthetic */ Runnable A03(C2553sd r3) {
        return r3.A08;
    }

    public final void A04() {
        this.A00.removeCallbacksAndMessages(null);
    }

    public final void A05() {
        this.A00.removeCallbacks(this.A08);
        A07(8);
    }

    public final void A06() {
        if (this.A06 == null) goto L6;
        this.A06.A04(EnumC2233nN.A0A, null);
    L6:
        if (this.A04.A0O(this.A05.A02(), true) == false) goto L10;
        this.A07.ABW(this.A09, this.A03);
        return;
    L10:
        if (TextUtils.isEmpty(this.A03.A00()) == true) goto L12;
        C2349pK.A0P(new C2349pK(), this.A05, AbstractC2354pP.A00(this.A03.A00()), this.A09);
        return;
    }

    public final void A07(int r4) {
        if (r4 != 0) goto L6;
        this.A02.setVisibility(0);
        this.A01.setVisibility(8);
        return;
    L6:
        this.A02.setVisibility(8);
        this.A01.setVisibility(0);
    }
}
