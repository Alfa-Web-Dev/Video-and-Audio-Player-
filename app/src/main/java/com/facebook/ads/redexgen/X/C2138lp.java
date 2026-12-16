package com.facebook.ads.redexgen.X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2138lp {
    public static Sensor A00;
    public static Sensor A01;
    public static SensorEventListener A02;
    public static SensorEventListener A03;
    public static SensorManager A04;
    public static byte[] A05;
    public static String[] A06;
    public static final Map<String, String> A07 = null;
    public static final AtomicReference<String> A08 = null;
    public static final String[] A09 = null;
    public static volatile float[] A0A;
    public static volatile float[] A0B;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 78);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A05 = new byte[]{-97, -12, -16, -14, -14, -12, -5, -12, 1, -2, -4, -12, 3, -12, 1, -18, -67, -65, -48, -59, -46, -59, -48, -43, 41, 54, 44, 58, 55, 49, 44, -10, 49, 54, 60, 45, 54, 60, -10, 41, 43, 60, 49, 55, 54, -10, 10, 9, 28, 28, 13, 26, 33, 39, 11, 16, 9, 22, 15, 13, 12, 23, 44, 23, 31, 34, 23, 24, 34, 27, 21, 35, 27, 35, 37, 40, 47, 33, 32, 51, 51, 36, 49, 56, -4, 1, -6, 11, 0, 2, 7, 0, 35, 47, 34, 34, 28, 48, 45, 30, 32, 34, -18, -20, -11, -20, -7, -16, -22, 19, 12, 29, 12, 19, -60, -63, -58, -77, -58, -69, -63, -64, -79, -60, -76, -78, -67, -74, 4, -10, -1, 4, 0, 3, 8, 9, -10, 9, 10, 8, 45, 40, 45, 26, 37, 24, 38, 30, 38, 40, 43, 50, 16, 17, -49};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A08(Context r4) {
        StatFs r3 = new StatFs(Environment.getDataDirectory().getPath());
        String r5 = String.valueOf(((long) r3.getAvailableBlocks()) * r3.getBlockSize());
        A08.set(r5);
        A07.put(A01(92, 10, 111), r5);
    }

    static {
        A06 = new String[]{"b6J5OF3acjfDP5XdyeFWlX714gZNNS0V", "bvdY52fd394YA8DHF2AacKmBhwZUhhl0", "30Yy9fi50QmMl9Boio33GGJ", "ecsdrzPzIBVEjJjtjF1fiRSY0Jbv5jtj", "QghajC4mni0N20aoGlTyG9Kdg8iFV0DW", "aGbfNp7N5f3KMLUY6R1I1ytOxUov95yg", "", ""};
        A03();
        A04 = null;
        A00 = null;
        A01 = null;
        A07 = new ConcurrentHashMap();
        A09 = new String[]{A01(152, 1, 74), A01(153, 1, 74), A01(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 1, 7)};
        A08 = new AtomicReference();
    }

    public C2138lp() {
    }

    public static String A00() {
        return A08.get();
    }

    public static Map<String, String> A02() {
        HashMap r3 = new HashMap();
        Map<String, String> currentAnalogInfo = A07;
        r3.putAll(currentAnalogInfo);
        A0C(r3);
        return r3;
    }

    public static /* synthetic */ void A04() {
        A06();
    }

    public static /* synthetic */ void A05() {
        A07();
    }

    public static synchronized void A06() {
        monitor-enter(C2138lp.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A04 == null) goto L7;
        A04.unregisterListener(A02);     // Catch: Throwable -> L10
    L7:
        A02 = null;     // Catch: Throwable -> L10
        monitor-exit(C2138lp.class);
    }

    public static synchronized void A07() {
        monitor-enter(C2138lp.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A04 == null) goto L7;
        A04.unregisterListener(A03);     // Catch: Throwable -> L10
    L7:
        A03 = null;     // Catch: Throwable -> L10
        monitor-exit(C2138lp.class);
    }

    public static void A09(Context r6) {
        ActivityManager.MemoryInfo r5 = new ActivityManager.MemoryInfo();
        ((ActivityManager) YI.A00((ActivityManager) r6.getSystemService(A01(16, 8, 14)))).getMemoryInfo(r5);
        Map<String, String> r4 = A07;
        String r3 = String.valueOf(r5.availMem);
        r4.put(A01(61, 16, 104), r3);
        Map<String, String> r7 = A07;
        String r8 = String.valueOf(r5.totalMem);
        r7.put(A01(140, 12, 107), r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context, com.facebook.ads.redexgen.X.lA] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.facebook.ads.redexgen.X.lA] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Intent] */
    public static void A0A(C2097lA r6) {
        r6 = AbstractC2353pO.A00(r6, null, new IntentFilter(A01(24, 37, 122)));     // Catch: IllegalArgumentException -> L24
        if (r6 != 0) goto L5;
        return;
    L5:
        int r5 = r6.getIntExtra(A01(109, 5, 89), -1);
        int scale = r6.getIntExtra(A01(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 5, 3), -1);
        int level = r6.getIntExtra(A01(134, 6, 71), -1);
        if (level != 2) goto L8;
    L9:
        boolean r7 = true;
    L10:
        float r4 = 0.0f;
        String[] r3 = A06;
        if (r3[0].charAt(26) != r3[1].charAt(26)) goto L13;
        String[] r8 = A06;
        r8[5] = "GHijperGL49tDJqi3Nx4WNVKDHMQfhGE";
        r8[3] = "9fIc9CBmAIH6SFr3nVJHHtzAM5Z6ICxj";
        if (scale <= 0) goto L18;
        r4 = (r5 / scale) * 100.0f;
    L18:
        A07.put(A01(77, 7, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), String.valueOf(r4));
        Map<String, String> r9 = A07;
        if (r7 == false) goto L23;
        String r10 = A01(1, 1, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
    L21:
        r9.put(A01(84, 8, 75), r10);
        return;
    L23:
        r10 = A01(0, 1, 33);
        goto L21
    L13:
        throw new RuntimeException();
    L8:
        if (level == 5) goto L9;
        r7 = false;
    L24:
        e = move-exception;
        r6.A08().ABz(A01(102, 7, 57), AbstractC2128lf.A1T, new C2129lg(e));
    }

    public static synchronized void A0B(C2097lA r6) {
        monitor-enter(C2138lp.class);
        A09(r6);     // Catch: Throwable -> L28
        A0A(r6);     // Catch: Throwable -> L28
        if (A04 != null) goto L11;
        A04 = (SensorManager) r6.getSystemService(A01(128, 6, 67));     // Catch: Throwable -> L28
        if (A04 != null) goto L11;
        monitor-exit(C2138lp.class);
        return;
    L11:
        if (A00 != null) goto L14;
        A00 = A04.getDefaultSensor(1);     // Catch: Throwable -> L28
    L14:
        if (A01 != null) goto L16;
        A01 = A04.getDefaultSensor(4);     // Catch: Throwable -> L28
    L16:
        C2135lm r3 = null;
        if (A02 != null) goto L22;
        A02 = new C2136ln(r3);     // Catch: Throwable -> L28
        if (A00 == null) goto L22;
        A04.registerListener(A02, A00, 3);     // Catch: Throwable -> L28
    L22:
        if (A03 != null) goto L26;
        A03 = new C2137lo(r3);     // Catch: Throwable -> L28
        if (A01 == null) goto L26;
        A04.registerListener(A03, A01, 3);     // Catch: Throwable -> L28
    L26:
        monitor-exit(C2138lp.class);
        return;
    L28:
        th = move-exception;
        throw th;
    }

    public static void A0C(Map<String, String> r8) {
        float[] r5 = A0A;
        float[] r6 = A0B;
        if (r5 == null) goto L7;
        int r4 = Math.min(A09.length, r5.length);
        int i3 = 0;
    L5:
        if (i3 >= r4) goto L7;
        r8.put(A01(2, 14, 65) + A09[i3], String.valueOf(r5[i3]));
        i3 = i3 + 1;
    L7:
        if (r6 == null) goto L11;
        int r7 = Math.min(A09.length, r6.length);
        int r9 = 0;
    L9:
        if (r9 >= r7) goto L14;
        r8.put(A01(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 9, 4) + A09[r9], String.valueOf(r6[r9]));
        r9 = r9 + 1;
        goto L9
    L14:
        return;
    }

    public static /* synthetic */ float[] A0D(float[] r3) {
        A0A = r3;
        return r3;
    }

    public static /* synthetic */ float[] A0E(float[] r3) {
        A0B = r3;
        return r3;
    }
}
