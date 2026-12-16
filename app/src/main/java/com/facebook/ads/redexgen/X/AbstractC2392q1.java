package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2392q1 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 73);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{46, 118, 110, 115, 109, 101, 34, 37, 56, 35, 48, 37, 36, 100, 39, 47, 62, 43, 100, 41, 37, 39};
    }

    public static boolean A02(Uri r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        String r4 = r6.getHost();
        String r3 = r6.getPath();
        if (A00(6, 16, 3).equals(r4) == false) goto L12;
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.startsWith(A00(0, 6, 72)) == false) goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    }

    public static boolean A03(C0952Hc r3, Uri r4) {
        if (C2339p8.A04() != null) goto L5;
    L12:
        return false;
    L5:
        if (ProcessUtils.isRemoteRenderingProcess() == false) goto L12;
        if (A02(r4) == false) goto L12;
        if (A04(r3, r4) == false) goto L12;
        return true;
    }

    public static boolean A04(C0952Hc r3, Uri r4) {
        AudienceNetworkRemoteServiceApi.HorizonWorldUrlLauncher launcher = C2339p8.A04();
        if (launcher != null) goto L5;
        return false;
    L5:
        return launcher.launchUrl(r3, r4);
    }
}
