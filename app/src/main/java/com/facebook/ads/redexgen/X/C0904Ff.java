package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0904Ff extends AbstractC2454r2 {
    public static byte[] A03;
    public C0952Hc A00;
    public InterfaceC2453r1 A01;
    public final C2509rv A02;

    static {
        A05();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 5);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A03 = new byte[]{-91, -50, -47, -43, -57, -126, -93, -58};
    }

    public C0904Ff(C0952Hc r3, AbstractC1043Ks r4, int r5) {
        super(r3);
        this.A00 = r3;
        setGravity(16);
        A04();
        this.A02 = new C2509rv(this.A00, r4, r5);
        A03();
    }

    public static /* synthetic */ InterfaceC2453r1 A00(C0904Ff r3) {
        return r3.A01;
    }

    public static /* synthetic */ C2509rv A01(C0904Ff r3) {
        return r3.A02;
    }

    private void A03() {
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        this.A02.setContentDescription(A02(0, 8, 93));
        this.A02.setActionClickListener(new ViewOnClickListenerC2472rK(this));
        addView(this.A02, r4);
    }

    private void A04() {
        View r3 = new View(this.A00);
        r3.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        addView(r3);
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

    public final void A0F() {
        this.A02.A08();
    }

    public final void A0G() {
        this.A02.A09();
    }

    public final void A0H(int r3, int r4) {
        this.A02.A0A(r3, r4);
    }

    public final void A0I(AbstractC1043Ks r3) {
        this.A02.A0B(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public int getToolbarActionMode() {
        return this.A02.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public int getToolbarHeight() {
        return AbstractC2454r2.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public InterfaceC2453r1 getToolbarListener() {
        return null;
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

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setFullscreen(boolean r3) {
    }

    public void setInitialUnskippableSeconds(int r3) {
        this.A02.setInitialUnskippableSeconds(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setPageDetails(C1758fZ r3, String r4, int r5, C1767fi r6) {
        this.A02.setInitialUnskippableSeconds(r5);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setPageDetailsVisible(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setProgress(float r3) {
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
        this.A02.setToolbarActionMode(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2454r2
    public void setToolbarListener(InterfaceC2453r1 r3) {
        this.A01 = r3;
    }
}
