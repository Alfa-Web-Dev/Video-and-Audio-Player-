package com.facebook.ads.redexgen.X;

import com.facebook.ads.AudienceNetworkAds;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class HN extends AbstractRunnableC2321oq {
    public static byte[] A02;
    public final /* synthetic */ AudienceNetworkAds.InitListener A00;
    public final /* synthetic */ AudienceNetworkAds.InitResult A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{113, 102, 105, 2, 75, 76, 75, 86, 75, 67, 78, 75, 88, 67, 86, 75, 77, 76, 2, 65, 77, 79, 82, 78, 71, 86, 71, 110, 52, 53, 62, 59, 62, 52, 69, 66, 89, 100, 86, 81, 82};
    }

    public HN(AudienceNetworkAds.InitListener r3, AudienceNetworkAds.InitResult r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        String r4 = A00(0, 27, 100);
        String r3 = A00(27, 7, 75);
        AbstractC2275o5.A05(A00(34, 7, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r4, r3);
        this.A00.onInitialized(this.A01);
    }
}
