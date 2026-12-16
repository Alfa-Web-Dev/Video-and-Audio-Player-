package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1044Kt extends AbstractC1950ik<C0909Fl> {
    public static final int A05 = 0;
    public InterfaceC1732f9 A00;
    public final List<GN> A01;
    public final int A02;
    public final C0952Hc A03;
    public final AbstractC1528bp A04;

    static {
        A05 = (int) (AbstractC2388px.A02 * 4.0f);
    }

    public AbstractC1044Kt(C3T r3, List<GN> r4, C0952Hc r5) {
        this.A04 = new C1047Ky(this);
        this.A03 = r5;
        this.A02 = r3.getChildSpacing();
        this.A01 = r4;
    }

    private ViewGroup.MarginLayoutParams A01(int r5) {
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-2, -1);
        int r4 = this.A02;
        if (r5 != 0) goto L6;
        r4 = r4 * 2;
    L6:
        if (r5 < (this.A01.size() - 1)) goto L10;
        int r6 = this.A02 * 2;
    L8:
        r3.setMargins(r4, 0, r6, 0);
        return r3;
    L10:
        r6 = this.A02;
        goto L8
    }

    public static /* synthetic */ InterfaceC1732f9 A02(AbstractC1044Kt r3) {
        return r3.A00;
    }

    public static /* synthetic */ AbstractC1528bp A03(AbstractC1044Kt r3) {
        return r3.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1950ik
    public final int A0B() {
        return this.A01.size();
    }

    public final void A0Q(ImageView r5, int r6) {
        GN r3 = this.A01.get(r6);
        C2254ni r4 = r3.A18();
        if (r4 == null) goto L6;
        AsyncTaskC0886En r7 = new AsyncTaskC0886En(r5, this.A03).A04();
        r7.A06(new C1046Kx(this, r6, r3));
        r7.A07(r4.getUrl());
        return;
    }

    public final void A0R(InterfaceC1732f9 r3) {
        this.A00 = r3;
    }

    public void A0S(C0909Fl r3, int r4) {
        r3.A0w().setLayoutParams(A01(r4));
    }
}
