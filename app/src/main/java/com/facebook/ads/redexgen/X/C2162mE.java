package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.os.Build;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2162mE {
    public static String A00;
    public static EnumC2384pt A01;
    public static byte[] A02;
    public static String[] A03;
    public static final Map<String, Integer> A04 = null;
    public static final AtomicInteger A05 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A02 = new byte[]{-87, -56, -51, -41};
    }

    static {
        A03 = new String[]{"pgH9SdtSFWTXX0l", "vxegEtvJMZ23RgjyHpc", "ulS7n8X7nNx1Irtm69lPCCFagtwQ2KXJ", "SMp4Mt4DU3EtKobKtaKcK4J1Rc2yK13N", "2t39yg7rltV6biRCRlaAvBIZnsjhSKww", "tY1PV27PV17ox8mww3so5aazg5RDJQQX", "2fotvTqtzlir49zwNSe", "KHZMFPmOyKnxl7a"};
        A05();
        A00 = null;
        A05 = new AtomicInteger(0);
        A04 = new HashMap();
    }

    public C2162mE() {
    }

    public static synchronized EnumC2384pt A00(C2097lA r3) {
        monitor-enter(C2162mE.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A01 != null) goto L7;
        A01 = AbstractC2385pu.A00(r3);     // Catch: Throwable -> L10
    L7:
        EnumC2384pt r4 = A01;     // Catch: Throwable -> L10
        monitor-exit(C2162mE.class);
        return r4;
    }

    public static Integer A01(String r3) {
        Map<String, Integer> r4 = A04;
        monitor-enter(r4);
        Integer r5 = A04.get(r3);     // Catch: Throwable -> L11
        if (r5 == null) goto L7;
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r5;
    L7:
        monitor-exit(r4);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ Map A03() {
        return A04;
    }

    public static /* synthetic */ AtomicInteger A04() {
        return A05;
    }

    public static void A06(C2097lA r3, String r4, Map<String, String> params) {
        if (A0A(r3) == false) goto L8;
        String r5 = C2332p1.A03(r4);
    L5:
        if (r5 == null) goto L9;
        String fingerprint = A02(1, 3, 55);
        params.put(fingerprint, r5);
        return;
    L9:
        return;
    L8:
        r5 = A00;
        goto L5
    }

    public static void A07(C2097lA r7, boolean r8) {
        if (A05.compareAndSet(0, 1) == true) goto L5;
        return;
    L5:
        A00(r7);
        SharedPreferences r5 = AbstractC2299oU.A00(r7);     // Catch: Exception -> L9
        C2139lq r4 = new C2139lq(r7);     // Catch: Exception -> L9
        String r3 = Build.FINGERPRINT + A02(0, 1, 30) + r4.A06();     // Catch: Exception -> L9
        A00 = r5.getString(r3, null);     // Catch: Exception -> L9
        FutureTask r6 = new FutureTask(new CallableC2161mD(r7, r4, r5, r3));     // Catch: Exception -> L9
        Executors.newSingleThreadExecutor().submit(r6);     // Catch: Exception -> L9
        if (r8 == false) goto L17;
        r6.get();     // Catch: Exception -> L9
        return;
    L17:
        return;
    L9:
        AtomicInteger r9 = A05;
        String[] r10 = A03;
        if (r10[1].length() == r10[6].length()) goto L13;
        Exception e3 = new RuntimeException();
        throw e3;
    L13:
        String[] r11 = A03;
        r11[7] = "qnCKfAZ4ZrzI6TW";
        r11[0] = "3RwSqq6UclGHbC0";
        r9.set(0);
    }

    public static void A08(C2097lA r3, boolean r4, String r5) {
        if (A0A(r3) == false) goto L6;
        A09(r3, r4, r5);
        return;
    L6:
        A07(r3, r4);
    }

    public static void A09(C2097lA r3, boolean r4, String r5) {
        if (r5 != null) goto L4;
        r5 = r3.getPackageName();
    L4:
        if (A0B(r5) == false) goto L7;
        return;
    L7:
        A00(r3);
        C2332p1 r6 = new C2332p1(r3, r5);
        r6.A06();     // Catch: Exception -> L11
        FutureTask r7 = new FutureTask(new CallableC2160mC(r6, r5));     // Catch: Exception -> L11
        Executors.newSingleThreadExecutor().submit(r7);     // Catch: Exception -> L11
        if (r4 == false) goto L23;
        r7.get();     // Catch: Exception -> L11
        return;
    L23:
        return;
    L12:
        monitor-enter(A04);
        A04.put(r5, 0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public static boolean A0A(C2097lA r3) {
        if (ProcessUtils.isRemoteRenderingProcess() == false) goto L5;
    L6:
        return true;
    L5:
        if (C2205mv.A2w(r3) == true) goto L6;
        return false;
    }

    public static boolean A0B(String r3) {
        Map<String, Integer> r4 = A04;
        monitor-enter(r4);
        int status = A01(r3).intValue();     // Catch: Throwable -> L12
        if (status == 0) goto L8;
        monitor-exit(r4);     // Catch: Throwable -> L12
        return true;
    L8:
        A04.put(r3, 1);     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return false;
    L12:
        th = move-exception;
        throw th;
    }
}
