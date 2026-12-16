package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.InterstitialAd;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1020Jv extends AbstractC1711eo {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C1009Jk A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{99, 114, 107, 29, 17, 16, 10, 12, 17, 18, 18, 27, 12, 94, 23, 13, 94, 16, 11, 18, 18};
    }

    static {
        A02 = new String[]{"", "lR4UvBki6PSdVcLREjEHAbqRd1OmLUQf", "DjKPGQUWmMf7x", "ODfaPUPPzX7KhktdCz15RADFZIjUcUTH", "SOtQhTlfKwNvvZXzwoqU2I3z2iEV30z7", "BHtVd6ktyCMEATMZK8J5wjGrCvXYI9tG", "P8UTzFKpwpJ94", "IxNcf87J3g"};
        A01();
    }

    public C1020Jv(C1009Jk r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A02() {
        if (C1009Jk.A01(this.A00) != null) goto L6;
        this.A00.A06.A0F().AAx();
        C1009Jk.A0C(this.A00, false);
        C1009Jk.A03(this.A00).onInterstitialActivityDestroyed();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A04() {
        if (C1009Jk.A01(this.A00) != null) goto L11;
        this.A00.A06.A0F().AAy();
        C1009Jk.A0C(this.A00, false);
        if (C1009Jk.A06(this.A00) != null) goto L7;
    L9:
        C1009Jk.A03(this.A00).onInterstitialDismissed(C1009Jk.A08(this.A00).A01());
        return;
    L7:
        if (C2205mv.A2D(this.A00.A06) == false) goto L9;
        C1009Jk.A06(this.A00).A0R(new C1021Jw(this));
        C1009Jk.A06(this.A00).A0M();
        C1009Jk.A06(this.A00).A0J();
        C1009Jk.A07(this.A00, null);
        goto L9
    L11:
        C1009Jk.A01(this.A00).show();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A05() {
        this.A00.A06.A0F().AAz();
        C1009Jk.A03(this.A00).onInterstitialDisplayed(C1009Jk.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A06() {
        C1009Jk.A03(this.A00).onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A07() {
        C1009Jk.A03(this.A00).onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A08() {
        C1009Jk.A03(this.A00).onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0C() {
        this.A00.A06.A0F().A3g();
        C1009Jk.A03(this.A00).onAdClicked(C1009Jk.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0D() {
        C1009Jk.A03(this.A00).onLoggingImpression(C1009Jk.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0E(View r3) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0F(InterfaceC1710en r8) {
        if (C1009Jk.A06(this.A00) != null) goto L6;
        InterfaceC2127le r5 = this.A00.A06.A08();
        int r4 = AbstractC2128lf.A0N;
        C2129lg r3 = new C2129lg(A00(3, 18, 0));
        r5.ABz(A00(0, 3, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), r4, r3);
        return;
    L6:
        C1009Jk.A0B(this.A00, true);
        C1009Jk.A05(this.A00, C1009Jk.A06(this.A00).A0H());
        boolean r6 = C1009Jk.A04(this.A00) instanceof AbstractC1043Ks;
        String[] r7 = A02;
        String r9 = r7[6];
        String r10 = r7[2];
        if (r9.length() != r10.length()) goto L9;
        String[] r11 = A02;
        r11[1] = "VeASnUkJuhfeOmGjJqk9CbDFf3FFhRFx";
        r11[5] = "TZLIDWk0RuIbUDThQePy8NEYvQ7OtG1H";
        if (r6 == false) goto L27;
        AbstractC1043Ks r12 = (AbstractC1043Ks) C1009Jk.A04(this.A00);
        int r13 = r12.A2y();
        String[] r14 = A02;
        String r15 = r14[0];
        String r16 = r14[3];
        if (r15.length() == r16.length()) goto L25;
        String[] r17 = A02;
        r17[6] = "g2LThTD3HDKTh";
        r17[2] = "DwNNkt8z8VoEk";
        if (r13 <= 0) goto L20;
    L16:
        C2355pQ r18 = new C2355pQ();
        if (r18.A09(this.A00.A06, C1009Jk.A08(this.A00).A08(), r12.A2y()) == false) goto L24;
        r18.A08(this.A00.A06, true);
        C1009Jk.A02(this.A00, r18.A06(this.A00.A06, C1009Jk.A08(this.A00).A0A(), C1009Jk.A08(this.A00).A08()));
        goto L20
    L24:
        r18.A08(this.A00.A06, false);
    L20:
        if (C1009Jk.A01(this.A00) == null) goto L23;
        r12.A3C(true);
        InterstitialAd.InterstitialLoadAdConfig loadAdConfig = C1009Jk.A01(this.A00).buildLoadAdConfig().withAdListener(new C1792g8(this, r12)).withCacheFlags(C1009Jk.A08(this.A00).A0B()).withRewardData(C1009Jk.A08(this.A00).A03()).build();
        C1009Jk.A01(this.A00).loadAd(loadAdConfig);
        return;
    L23:
        C1009Jk.A03(this.A00).onAdLoaded(C1009Jk.A08(this.A00).A01());
        return;
    L25:
        if (r13 <= 0) goto L20;
    L27:
        C1009Jk.A03(this.A00).onAdLoaded(C1009Jk.A08(this.A00).A01());
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0G(C2264nt r6) {
        this.A00.A06.A0F().A3j(C2418qS.A01(C1009Jk.A00(this.A00)), r6.A03().getErrorCode(), r6.A04());
        C1009Jk.A03(this.A00).onError(C1009Jk.A08(this.A00).A01(), AbstractC2357pS.A00(r6));
    }
}
