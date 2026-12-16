package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.AdSDKNotificationListener;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1813gT implements Runnable {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ String A00;
    public final /* synthetic */ List A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 19);
        String[] r9 = A03;
        if (r9[1].length() == r9[0].length()) goto L9;
        String[] r10 = A03;
        r10[2] = "PBcjmF449O2ALurV1e1gxRld5UP64De9";
        r10[7] = "bFbD54V4FV2Kx5Uvd678uCerr9Gu9fe1";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A02 = new byte[]{-128, -119, 126, -115, -108, -117, -113, -128, 127, 122, 126, -117, -120, -113, -109, -106, -104, -117, -103, -103, -113, -107, -108};
    }

    static {
        A03 = new String[]{"", "R2h4cPa", "8K6r33o48istIkLwCuAfGDqRYcEBFJta", "JrgImPTdAC8EkycOMZgSjkdVNJJcyT0z", "UmabyHZVDvNoGZWIzd7OnW5h8PImv1dX", "9OHeUl2dxQ9y3g7sK1669", "ejdw", "orFgTMj4gc7nxjDrulE2T1NaHiTuAbhe"};
        A01();
    }

    public RunnableC1813gT(List r3, String r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return;
    L14:
        Iterator r5 = this.A01.iterator();     // Catch: Throwable -> L11
    L8:
        if (r5.hasNext() == false) goto L10;
        AdSDKNotificationListener r4 = (AdSDKNotificationListener) r5.next();     // Catch: Throwable -> L11
        Bundle data = new Bundle();     // Catch: Throwable -> L11
        data.putString(A00(0, 13, 8), this.A00);     // Catch: Throwable -> L11
        r4.onAdEvent(A00(13, 10, 19), data);     // Catch: Throwable -> L11
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
