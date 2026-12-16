package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2373pi {
    public static String[] A07;
    public float A00;
    public float A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final InterfaceC2372ph A06;

    static {
        A07 = new String[]{"AKWVUs1l0Ice5I6VX", "CXPBWDMo1Zqj2yCW5W30Ut48PEWYgYey", "QYYsUNIn7qky9LY", "uhDWqwwqE26XK4rQkizWNR4dlHqM4UZ3", "ZNpftHLPxc7R9PnANzOwdg7R2ap4pSI6", "3ke", "xa09Mpjas6OdUQMP5Qo7kdS83JfCqy78", "u6CBuCaaqyjpN4LkQhRqLLvzhKEDnG9S"};
    }

    public C2373pi(int r3, float r4, long r5, Handler r6, InterfaceC2372ph r7) {
        this(r3, r7, r6);
        this.A02 = r5;
        this.A01 = r4;
    }

    public C2373pi(int r3, InterfaceC2372ph r4) {
        this(r3, r4, new Handler());
    }

    public C2373pi(int r3, InterfaceC2372ph r4, Handler r5) {
        this.A04 = false;
        this.A00 = r3;
        this.A06 = r4;
        this.A05 = r5;
        this.A02 = 250;
        this.A01 = 0.25f;
    }

    public static /* synthetic */ long A00(C2373pi r3) {
        return r3.A02;
    }

    public static /* synthetic */ Handler A01(C2373pi r3) {
        return r3.A05;
    }

    private void A02() {
        this.A00 -= this.A01;
        this.A06.AGc(this.A00);
        if (this.A00 > 0.0f) goto L12;
        boolean r3 = this.A03;
        if (A07[4].charAt(25) == 'L') goto L11;
        A07[6] = "KuCOx1ArmKJG2Js90Y8iwcXaowa3uSzZ";
        if (r3 == true) goto L13;
        this.A03 = true;
        this.A06.AET();
        this.A04 = false;
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A03(C2373pi r3) {
        r3.A02();
    }

    public final boolean A04() {
        if (this.A00 > 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A05() {
        return this.A04;
    }

    public final boolean A06() {
        if (A05() == true) goto L5;
        return false;
    L5:
        this.A04 = false;
        return true;
    }

    public final boolean A07() {
        if (A04() == false) goto L8;
        if (this.A03 == true) goto L8;
        this.A03 = true;
        this.A06.AET();
    L8:
        if (A04() == true) goto L12;
        if (A05() == true) goto L12;
        this.A04 = true;
        this.A06.AGc(this.A00);
        this.A05.postDelayed(new G4(this), this.A02);
        return true;
    L12:
        if (A07[4].charAt(25) == 'L') goto L16;
        String[] r3 = A07;
        r3[3] = "u6tCNg8GXSpiTqjQspDcQdpU9nt4kRaX";
        r3[7] = "uRN5Zlx2bfjM01c7Y9BPyYrHFfBp2TpI";
        return false;
    L16:
        throw new RuntimeException();
    }
}
