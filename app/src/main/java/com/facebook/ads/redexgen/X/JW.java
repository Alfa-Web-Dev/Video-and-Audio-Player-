package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdListener;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAdListener;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JW implements InterfaceC2094l7 {
    public static String[] A0E;
    public int A00;
    public long A01;
    public AdExperienceType A02;
    public RewardData A03;
    public RewardedVideoAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public com.facebook.ads.Ad A09;
    public WeakReference<com.facebook.ads.Ad> A0A;
    public final C0952Hc A0B;
    public final InterfaceC2153m5 A0C;
    public final String A0D;

    static {
        A0E = new String[]{"pQFQWrff5apwgeDCfICDjWO2FINXUEGY", "Zrlf7mbphLj9aknW7PcFFQ", "n3KJlhWP5Ju2JP4ez23sn5JFnk3TGtqs", "LKe9A2", "QZ6oU5eByjCJaazPOJhmSAWWHc", "bIzEhjdis4s2Gtu6NLj44xIWpvJeHb48", "cSwbeF06gtlZkK5ZI0p5Ev", "223A19fPLhE6SS6l"};
    }

    public JW(C0952Hc r3, String r4, com.facebook.ads.Ad r5, InterfaceC2153m5 r6) {
        this.A00 = -1;
        this.A0B = r3;
        this.A0D = r4;
        this.A09 = r5;
        this.A0A = new WeakReference(r5);
        this.A0C = r6;
        this.A01 = -1;
        r3.A0N(this);
    }

    private final RewardedVideoAdListener A00() {
        return this.A04;
    }

    public final C0952Hc A01() {
        return this.A0B;
    }

    public final void A02(com.facebook.ads.Ad r5) {
        if (r5 != null) goto L10;
        C0952Hc r3 = this.A0B;
        String[] r4 = A0E;
        String r6 = r4[1];
        String r7 = r4[7];
        if (r6.length() == r7.length()) goto L9;
        A0E[4] = "e0pPDU8i87wGcMU5DIxBijYJQd";
        if (C2205mv.A0t(r3) == true) goto L10;
        return;
    L9:
        throw new RuntimeException();
    L10:
        this.A09 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2094l7
    public final com.facebook.ads.Ad A7K() {
        if (this.A09 == null) goto L7;
        return this.A09;
    L7:
        return this.A0A.get();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2094l7
    public final /* bridge */ /* synthetic */ AdListener A7O() {
        return A00();
    }
}
