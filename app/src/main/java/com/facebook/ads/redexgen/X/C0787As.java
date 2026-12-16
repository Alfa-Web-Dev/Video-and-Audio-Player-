package com.facebook.ads.redexgen.X;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.As, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0787As implements InterfaceC1657dv {
    public static String[] A0B;
    public View A00;
    public C0798Bd A01;
    public EnumC1641de A02;
    public boolean A03;
    public final Handler A04;
    public final BL A05;
    public final BF A06;
    public final BD A07;
    public final B4 A08;
    public final boolean A09;
    public final boolean A0A;

    static {
        A0B = new String[]{"82Zz8oCZg8zkkbzw8opl2Yz4CtrF2SDp", "9Qv", "sj5N5SmrmBRQmWue5o8rJw6ys3alFtJa", "lBA7odrZYL425", "CSSBUKaIJSWMhqfJuWGnuyX4cipoTk5I", "IDQP5gLMbSSnC18VVbdsGZXvkzghwpNg", "Yf1MSxzKxHs57zUlY7hI2xykX4pHUq1P", "T3bn0lMwtbok5v0PvXD6574OGDOrX6LS"};
    }

    public C0787As(View r3, EnumC1641de r4, boolean r5) {
        this(r3, r4, r5, false);
    }

    public C0787As(View r3, EnumC1641de r4, boolean r5, boolean r6) {
        this.A06 = new C5K(this);
        this.A07 = new C5J(this);
        this.A05 = new C5I(this);
        this.A08 = new C5H(this);
        this.A03 = true;
        this.A04 = new Handler();
        this.A09 = r5;
        this.A0A = r6;
        A08(r3, r4);
    }

    public static /* synthetic */ Handler A00(C0787As r3) {
        return r3.A04;
    }

    public static /* synthetic */ View A01(C0787As r3) {
        return r3.A00;
    }

    public static /* synthetic */ C0798Bd A02(C0787As r3) {
        return r3.A01;
    }

    public static /* synthetic */ EnumC1641de A03(C0787As r3) {
        return r3.A02;
    }

    public static /* synthetic */ EnumC1641de A04(C0787As r3, EnumC1641de r4) {
        r3.A02 = r4;
        return r4;
    }

    private void A05() {
        this.A00.animate().alpha(0.0f).setDuration(500).setListener(new C1644dh(this));
    }

    private void A06(int r3, int r4) {
        this.A04.removeCallbacksAndMessages(null);
        this.A00.clearAnimation();
        this.A00.setAlpha(r3);
        this.A00.setVisibility(r4);
    }

    private void A07(AnimatorListenerAdapter r4) {
        this.A00.setVisibility(0);
        this.A00.animate().alpha(1.0f).setDuration(500).setListener(r4);
    }

    private final void A08(View r4, EnumC1641de r5) {
        this.A02 = r5;
        this.A00 = r4;
        this.A00.clearAnimation();
        if (r5 != EnumC1641de.A04) goto L8;
        this.A00.setAlpha(0.0f);
        String[] r3 = A0B;
        String r6 = r3[5];
        String r7 = r3[0];
        if (r6.charAt(26) == r7.charAt(26)) goto L10;
        String[] r8 = A0B;
        r8[5] = "3OWa54Sl5zOXBo6RskK22JrE4LW5JWKj";
        r8[0] = "lt7hksMEFpJVhV2333OBcIopOVPW9bfy";
        this.A00.setVisibility(8);
        return;
    L10:
        throw new RuntimeException();
    L8:
        this.A00.setAlpha(1.0f);
        this.A00.setVisibility(0);
    }

    public static /* synthetic */ void A09(C0787As r3) {
        r3.A05();
    }

    public static /* synthetic */ void A0A(C0787As r3, int r4, int r5) {
        r3.A06(r4, r5);
    }

    public static /* synthetic */ void A0B(C0787As r3, AnimatorListenerAdapter r4) {
        r3.A07(r4);
    }

    public static /* synthetic */ boolean A0C(C0787As r3) {
        return r3.A03;
    }

    public static /* synthetic */ boolean A0D(C0787As r3) {
        return r3.A09;
    }

    public static /* synthetic */ boolean A0E(C0787As r3) {
        return r3.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ABd(C0798Bd r5) {
        this.A01 = r5;
        r5.getEventBus().A03(new AbstractC2174mQ[]{this.A06, this.A07, this.A08, this.A05});
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1657dv
    public final void ALq(C0798Bd r6) {
        A06(1, 0);
        if (r6 == null) goto L5;
        r6.getEventBus().A04(new AbstractC2174mQ[]{this.A05, this.A08, this.A07, this.A06});
    L5:
        this.A01 = null;
    }
}
