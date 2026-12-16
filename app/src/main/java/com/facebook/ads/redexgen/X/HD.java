package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.bridge.fbsdk.FBLoginASID;
import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HD implements InterfaceC2102lF {
    public static byte[] A01;
    public static String[] A02;
    public final C2097lA A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 16);
        String[] r8 = A02;
        if (r8[2].length() == r8[4].length()) goto L9;
        String[] r9 = A02;
        r9[0] = "3cPMFplOUK5Ssg4O5bRCUJRCJG4m75Bq";
        r9[6] = "bSCrfJrMY4RCrVdm5HRU5l61ngvuX2qf";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-81, -36, -46, -32, -35, -41, -46};
    }

    static {
        A02 = new String[]{"5s7Vvh0NyBhQSPw27iRWGG1DtqQsP1Sv", "FrTyZebbkrmGpsa0d1dFSR1fbKrcWzi5", "vbBgTS8gp4295EX74czAq4g", "ai", "WolquZ0AL0Qdfn", "cakCtq0fnE5al5DYRrCiV1B2lu7xESbR", "HXQXhYUpdji2Kg3a54R03lC9IEJsCvaM", "NPxj8bqKiKcB9Z0ZqCVSMRQGt9eaxHA1"};
        A01();
    }

    public HD(C2097lA r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String A7j() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String A8h() {
        return AbstractC2295oP.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String A8i() {
        return FBLoginASID.getFBLoginASID();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String A98() {
        return AdInternalSettings.getMediationService();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String A9F() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final InterfaceC2101lE A9a() {
        AdvertisingId r3 = AdvertisingId.getAdvertisingIdInfoDirectly(this.A00);
        if (r3 != null) goto L7;
        return null;
    L7:
        return new HE(this, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String AA3() {
        return AdInternalSettings.getUrlPrefix();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String AA5() {
        return A00(0, 7, 94);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final String AA6() {
        return BuildConfigApi.getVersionName(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2102lF
    public final boolean AB6() {
        return BuildConfigApi.isDebug();
    }
}
