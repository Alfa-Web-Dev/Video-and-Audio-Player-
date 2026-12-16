package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0777Ai implements InterfaceC1598cx {
    public TransitionDrawable A00;
    public TransitionDrawable A01;
    public EnumC1602d1 A02;
    public final int A03;
    public final Drawable A04;
    public final Drawable A05;
    public final Handler A06;
    public final View A07;

    public C0777Ai(View r6, int r7, Drawable r8, Drawable r9) {
        this.A06 = new Handler();
        this.A02 = EnumC1602d1.A05;
        this.A03 = r7;
        this.A07 = r6;
        this.A05 = r8;
        this.A04 = r9;
        this.A01 = new TransitionDrawable(new Drawable[]{r8, r9});
        this.A01.setCrossFadeEnabled(true);
        this.A00 = new TransitionDrawable(new Drawable[]{r9, r8});
        this.A00.setCrossFadeEnabled(true);
        AbstractC2428qc.A0W(this.A07, this.A01);
    }

    public static /* synthetic */ Drawable A00(C0777Ai r3) {
        return r3.A04;
    }

    public static /* synthetic */ Drawable A01(C0777Ai r3) {
        return r3.A05;
    }

    public static /* synthetic */ View A02(C0777Ai r3) {
        return r3.A07;
    }

    public static /* synthetic */ EnumC1602d1 A03(C0777Ai r3, EnumC1602d1 r4) {
        r3.A02 = r4;
        return r4;
    }

    private void A04(boolean r5) {
        this.A06.removeCallbacksAndMessages(null);
        if (r5 == false) goto L6;
        this.A02 = EnumC1602d1.A06;
        AbstractC2428qc.A0W(this.A07, this.A00);
        this.A00.startTransition(this.A03);
        this.A06.postDelayed(new C0778Aj(this), this.A03);
        return;
    L6:
        AbstractC2428qc.A0W(this.A07, this.A05);
        this.A02 = EnumC1602d1.A05;
    }

    private void A05(boolean r5) {
        this.A06.removeCallbacksAndMessages(null);
        if (r5 == false) goto L6;
        this.A02 = EnumC1602d1.A04;
        AbstractC2428qc.A0W(this.A07, this.A01);
        this.A01.startTransition(this.A03);
        this.A06.postDelayed(new C0779Ak(this), this.A03);
        return;
    L6:
        AbstractC2428qc.A0W(this.A07, this.A04);
        this.A02 = EnumC1602d1.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void A4b(boolean r3, boolean r4) {
        if (r4 == false) goto L5;
        A04(r3);
        return;
    L5:
        A05(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final EnumC1602d1 A9o() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void cancel() {
        this.A06.removeCallbacksAndMessages(null);
        this.A01.resetTransition();
        this.A00.resetTransition();
        if (this.A02 != EnumC1602d1.A04) goto L7;
        EnumC1602d1 r3 = EnumC1602d1.A05;
    L5:
        this.A02 = r3;
        return;
    L7:
        r3 = EnumC1602d1.A03;
        goto L5
    }
}
