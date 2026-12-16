package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2607tV extends RelativeLayout {
    public static InterfaceC2461r9 A05;
    public static byte[] A06;
    public static String[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public IP A00;
    public C0952Hc A01;
    public C3S A02;
    public C0895Ew A03;
    public C2661uO A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A07[6].length() == 9) goto L11;
        String[] r9 = A07;
        r9[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
        r9[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_HOST_RESOLVER_QUEUE_TOO_LARGE);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, -60, -14, 5, 24, 13, 26, 9, -60, 26, 13, 9, 27, -60, 5, 8, 9, 20, 24, 9, 22, -60, 13, 23, 18, -53, 24, -60, 7, 22, 9, 5, 24, 9, 8, -60, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A07 = new String[]{"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
        A02();
        A09 = AbstractC2386pv.A0y;
        A08 = A09 * 10;
        A0A = (int) (AbstractC2388px.A02 * 15.0f);
        A05 = new C0894Ev();
    }

    public C2607tV(C0952Hc r3) {
        super(r3);
        this.A01 = r3;
        this.A02 = new C3S(r3);
        AbstractC2428qc.A0L(this.A02);
        this.A00 = new C7O();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        r4.addRule(13);
        addView(this.A02, r4);
    }

    private ArrayList<C2282oC> A01(AbstractC1043Ks r7) {
        if (r7 == null) goto L4;
        List<C1737fE> r5 = r7.A39();
        ArrayList<C2282oC> r4 = new ArrayList(r5.size());
        int r3 = 0;
    L7:
        if (r3 >= r5.size()) goto L9;
        C1737fE r6 = r5.get(r3);
        r4.add(new C2282oC(r3, r5.size(), r6));
        r3 = r3 + 1;
        goto L7
    L9:
        return r4;
    L4:
        return new ArrayList();
    }

    public static /* synthetic */ void A03(C2607tV r3, int r4) {
        r3.setUpLayoutForCardAtIndex(r4);
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(GN r12, int r13) {
        ArrayList<C2282oC> r3 = A01(r12.A13());
        this.A02.setCardsInfo(r3);
        this.A03 = new C0895Ew(this.A01, r3, r12.A13(), this.A01.A02().A0A(), r12, A05, r12.A13().A37(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        if (r13 == 0) goto L8;
    L4:
        int r14 = r13 - A08;
        if (A07[4].charAt(22) == 'f') goto L10;
        A07[5] = "x3kPSyXPXXgJlLSMaorwFJdxdHWI";
        this.A03.A0Q(r14, 16, 0);
        this.A03.A0G();
        setupDotsLayout(r12, r3);
        return;
    L10:
        throw new RuntimeException();
    L8:
        r13 = AbstractC2388px.A04.widthPixels;
        goto L4
    }

    public final void A06(C1518bf r7) {
        if (this.A03 == null) goto L7;
        this.A03.A0R(r7);
    L5:
        this.A02.A27(r7);
        return;
    L7:
        InterfaceC2127le r5 = this.A01.A08();
        int r4 = AbstractC2128lf.A1v;
        C2129lg r3 = new C2129lg(A00(0, 51, 45));
        r5.ABz(A00(51, 7, 29), r4, r3);
        goto L5
    }

    public static InterfaceC2461r9 getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        if (r5 == true) goto L4;
    L6:
        super.onLayout(r5, r6, r7, r8, r9);
        return;
    L4:
        if (this.A03 == null) goto L6;
        int r3 = (r8 - r6) - A08;
        this.A03.A0Q(r3, 16, 0);
        goto L6
    }

    private void setUpLayoutForCardAtIndex(int r3) {
        if (this.A04 == null) goto L6;
        this.A04.A00(r3);
        return;
    }

    private void setupDotsLayout(GN r5, ArrayList<C2282oC> r6) {
        this.A02.getCarouselCardBehaviorHelper().A0i(new C0893Eu(this));
        this.A04 = new C2661uO(this.A01, r5.A13().A31().A01(), r6.size());
        AbstractC2428qc.A0L(this.A04);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(3, this.A02.getId());
        r3.setMargins(0, A0A, 0, 0);
        addView(this.A04, r3);
    }
}
