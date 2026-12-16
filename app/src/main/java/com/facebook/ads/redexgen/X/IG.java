package com.facebook.ads.redexgen.X;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IG extends AbstractC1711eo {
    public static byte[] A03;
    public View A00;
    public final C1999jX A01;
    public final C7C A02;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 53);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, -58, 22, 24, 11, 25, 11, 20, 26, -58, 20, 27, 18, 18, -58, 7, 10, -4, 15, 11, 29};
    }

    public IG(C1999jX r3) {
        this.A02 = r3.A09();
        this.A01 = r3;
    }

    public static /* synthetic */ View A00(IG r3) {
        return r3.A00;
    }

    public static /* synthetic */ C1999jX A01(IG r3) {
        return r3.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0C() {
        this.A02.A0R().A4v();
        AbstractC2312oh.A00(new II(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0D() {
        this.A02.A0R().A4y();
        AbstractC2312oh.A00(new IH(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0E(View r4) {
        if (r4 == null) goto L24;
        this.A02.A0R().A4x();
        this.A00 = r4;
        this.A01.A07().removeAllViews();
        this.A01.A07().addView(this.A00);
        if ((this.A00 instanceof C0888Ep) == false) goto L6;
    L7:
        AbstractC2269nz.A01(this.A01.A05(), this.A00, this.A01.A0A());
    L8:
        C07127e controller = this.A01.A08();
        if (controller == null) goto L11;
        controller.A0K();
    L11:
        AbstractC2312oh.A00(new IJ(this));
        this.A01.A0B(this.A01.A07(), this.A00);
        if (C2205mv.A1B(this.A01.A07().getContext()) == false) goto L25;
        C2617tf r3 = new C2617tf();
        this.A01.A0D(r3);
        r3.A0C(this.A01.getPlacementId());
        r3.A0B(this.A01.A07().getContext().getPackageName());
        if (this.A01.A08() == null) goto L19;
        if (this.A01.A08().A0I() == null) goto L19;
        r3.A09(this.A01.A08().A0I().A0C());
    L19:
        if ((this.A00 instanceof C0888Ep) == false) goto L21;
        r3.A0A(((C0888Ep) this.A00).getViewabilityChecker());
    L21:
        this.A00.setOnLongClickListener(new ViewOnLongClickListenerC2007jf(this, r3));
        this.A00.getOverlay().add(r3);
        return;
    L25:
        return;
    L6:
        if ((this.A00 instanceof C2483rV) == false) goto L8;
    L24:
        throw new IllegalStateException(A02(0, 26, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0F(InterfaceC1710en r3) {
        InterfaceC1096Mw r4 = this.A02.A0R();
        if (this.A01.A08() == null) goto L9;
        boolean r5 = true;
    L5:
        r4.A4w(r5);
        if (this.A01.A08() == null) goto L10;
        this.A01.A08().A0L();
        return;
    L10:
        return;
    L9:
        r5 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1711eo
    public final void A0G(C2264nt r6) {
        this.A02.A0R().A3j(C2418qS.A01(this.A01.A04()), r6.A03().getErrorCode(), r6.A04());
        AbstractC2312oh.A00(new IK(this, r6));
    }
}
