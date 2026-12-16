package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.ads.AdSDKNotificationListener;
import com.facebook.ads.AdSDKNotificationManager;
import com.facebook.ads.internal.adnotification.InternalAppAdCTAClickNotificationListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1814gU {
    public static String A00;
    public static String A01;
    public static byte[] A02;
    public static String[] A03;
    public static final AtomicReference<InternalAppAdCTAClickNotificationListener> A04 = null;
    public static final AtomicReference<InterfaceC1816gW> A05 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A03;
        if (r9[1].length() != r9[6].length()) goto L6;
        String[] r10 = A03;
        r10[4] = "cBhVIjV6UO6jarVxZum0dLoV7Q4gGeII";
        r10[7] = "BtlpZj9vLPPbA7qxxK1kj3SzeQP234qy";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 36);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {-77, -72, -62, -65, -69, -80, -56, -82, -75, -66, -63, -68, -80, -61, -76, -77, -122, -75, -75, -122, -87, -120, -103, -122, -120, -79, -82, -88, -80, -63, -64, -101, -65, -62, -60, -73, -59, -59, -69, -63, -64, -30, -45, -38, -50, -27, -44, -31, -30, -40, -34, -35};
        String[] r4 = A03;
        String r5 = r4[4];
        String r6 = r4[7];
        if (r5.charAt(15) != r6.charAt(15)) goto L5;
        String[] r7 = A03;
        r7[2] = "6qg4xfXwekwDj2CeiXKYE384ubxLDeDe";
        r7[0] = "5Jma2yQ39jKE8PrbkQun1IAmWMo3kxRK";
        A02 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"78TvrWrHITRtieA2aTZi7qGWep2YDkX8", "pzh2FSdk8lA8IEfeF2CHaKG74jiQkzm6", "e1UmnQ13KNVU9kfLy1zUG0R5Wg3D3Vxv", "iqdWqB4cDAgyJmdUjGJBf18VS20IF0", "aCJrJXaMgQYbFpNxZNo5rt2Yg7XwlbIh", "HWzkgsMlanMydXPZ0BVCAZ4YRg9FuHQF", "Y4r64RXWGr9DYp3ACfceM4olVAvOCspF", "euzuGPHfToMxjJDxa7gG9F0GQ9FWJDUb"};
        A01();
        A01 = A00(41, 11, 75);
        A00 = A00(0, 14, 43);
        A05 = new AtomicReference();
        A04 = new AtomicReference();
    }

    public static void A02(String r3, Bundle r4) {
        A05.get();
        if (0 == 0) goto L7;
        r4.getString(A01);
        r4.getString(A00);
        throw new NullPointerException(A00(29, 12, 46));
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return;
    L9:
        List<AdSDKNotificationListener> listeners = AdSDKNotificationManager.getNotificationListeners();
        monitor-enter(listeners);
        ArrayList r5 = new ArrayList(AdSDKNotificationManager.getNotificationListeners());     // Catch: Throwable -> L15
        monitor-exit(listeners);     // Catch: Throwable -> L15
        ExecutorC2421qV.A00(new RunnableC1813gT(r5, r3));
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static void A03(String r3, String r4, String r5) {
        if (A04 != null) goto L5;
        return;
    L5:
        if (A04.get() == null) goto L9;
        A04.get();
        throw new NullPointerException(A00(14, 15, 33));
    }
}
