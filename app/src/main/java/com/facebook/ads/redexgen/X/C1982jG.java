package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1982jG {
    public static String[] A05;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    static {
        A05 = new String[]{"IS69BmVCyt3r7rCL06vW", "i2lfi3JYyaWanuhNA9EoVixSZwQkBGPJ", "IP2snh2DbdtJP84nmUNUnat", "M7qM02aMAAjP0VsgCoHzcI67snq6Xoz6", "g2Y2aWNGMjfm3AzRUQfTQ", "z59QBS9AE5GFtdBn17xV89BNaNN5ntVX", "icRlwMXc031dCVyQa9g0z", "JdVLDxEugZkBcdzJI35N90WET0E7DRJI"};
    }

    public C1982jG() {
        this.A00 = 0;
    }

    private final int A00(int r3, int r4) {
        if (r3 <= r4) goto L5;
        return 1;
    L5:
        if (r3 != r4) goto L8;
        return 2;
    L8:
        return 4;
    }

    public final void A01() {
        this.A00 = 0;
    }

    public final void A02(int r3) {
        this.A00 |= r3;
    }

    public final void A03(int r3, int r4, int r5, int r6) {
        this.A04 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A01 = r6;
    }

    public final boolean A04() {
        if ((this.A00 & 7) != 0) goto L5;
    L7:
        int r3 = this.A00 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        String[] r4 = A05;
        String r5 = r4[5];
        String r6 = r4[7];
        if (r5.charAt(13) != r6.charAt(13)) goto L10;
        A05[0] = "xw0gZhFc6GA1WyK2bJob";
        if (r3 == 0) goto L17;
        if ((this.A00 & (A00(this.A02, this.A03) << 4)) != 0) goto L17;
        return false;
    L17:
        if ((this.A00 & 1792) == 0) goto L22;
        if ((this.A00 & (A00(this.A01, this.A04) << 8)) != 0) goto L22;
        return false;
    L22:
        if ((this.A00 & 28672) != 0) goto L24;
        return true;
    L24:
        if ((this.A00 & (A00(this.A01, this.A03) << 12)) != 0) goto L28;
        return false;
    L28:
        return true;
    L10:
        throw new RuntimeException();
    L5:
        if ((this.A00 & (A00(this.A02, this.A04) << 0)) != 0) goto L7;
        return false;
    }
}
