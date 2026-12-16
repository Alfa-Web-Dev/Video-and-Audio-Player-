package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2237nR {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;
    public static final Map<String, Integer> A03 = null;
    public static final AtomicInteger A04 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 7);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{57, 43, 89, 112, -126, 43, -127, 108, 119, -128, 112, 69, 43, 96, 111, 87, 124, -122, -125, 116, -121, 118, 123, 124, -127, 122, 51, 127, -126, 118, 116, 127, 51, 118, -126, -120, -127, -121, 120, -123, -122, 77, 51, 122, -97, -108, -93, -106, -98, -106, -97, -91, -102, -97, -104, 81, -108, -96, -90, -97, -91, -106, -93, 107, 81, -56, -21, -33, -35, -24, -65, -21, -15, -22, -16, -31, -18, -17, 116, 119, 119, 124, -121, 124, -126, -127, 116, 127, 114, 124, -127, 121, -126, -43, -24, -24, -39, -31, -28, -24, -111, -113, -93, -107, -106, -94, -115, -109, -90, -111, -109, -98, -94, -105, -99, -100, -46, -34, -36, -99, -43, -48, -46, -44, -47, -34, -34, -38, -99, -48, -45, -30, -99, -69, -66, -78, -80, -69, -50, -78, -66, -60, -67, -61, -76, -63, -62, -103, -106, -87, -106, -42, -25, -42, -33, -27, -28, -49, -46, -58, -60, -49, -62, -58, -46, -40, -47, -41, -56, -43, -42, -121, 120, -112, -125, -122, 120, 123, -95, -94, -113, -111, -103, -94, -96, -113, -111, -109, -124, -122, 115, -123, -118, -127, 118, -37, -35, -54, -36, -31, -40, -51, -57, -53, -41, -52, -51};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A06(C2097lA r7, InterfaceC1503bQ r8, Map<String, ?> r9) throws JSONException {
        HashMap r6 = new HashMap();
        r6.put(A01(93, 7, 109), A01(13, 1, 41));
        A0A(r7, r6);
        HashMap r4 = new HashMap();
        r4.put(A01(TsExtractor.TS_PACKET_SIZE, 7, 10), A01(157, 14, 92));
        r4.put(A01(195, 12, 97), String.valueOf(3501));
        r4.put(A01(100, 16, 39), A01(14, 1, 55));
        r4.put(A01(178, 10, 39), A01(65, 13, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        JSONObject r3 = new JSONObject();
        Iterator<Map.Entry<String, ?>> r5 = r9.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        Map.Entry<String, ?> r10 = r5.next();
        r3.put(r10.getKey(), String.valueOf(r10.getValue()));
        goto L4
    L7:
        if (r7.A05().AB6() == false) goto L9;
        String r11 = A01(15, 28, 12) + r3.toString(2);
    L9:
        r4.put(A01(78, 15, 12), r3.toString());
        A0A(r7, r4);
        C2158mA r12 = r7.A09();
        JSONObject r13 = C2130lh.A05(new C2132lj(r12.A01(), r12.A02(), r4));
        JSONArray r14 = new JSONArray();
        r14.put(r13);
        JSONObject r15 = new JSONObject();
        r15.put(A01(147, 4, 46), new JSONObject(r6));
        r15.put(A01(151, 6, 106), r14);
        C1446aV r16 = new C1446aV();
        r16.A07(A01(WebmConstants.MkvEbmlElement.PREV_SIZE, 7, 16), r15.toString());
        r8.AIC(r7.A05().A8h(), r16.A08(), new C0932Gi(r7));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0A(C2097lA r3, Map<String, String> r4) {
        r4.putAll(r3.A04().A69());
    }

    static {
        A01 = new String[]{"8rCQ87LDNJC1DhxZ6fCr2sl9z", "5Hodpo98FOR", "IALBcgKUANLjYRQ96HtZ7fzkbeR9jBcx", "zTQAh3vDqOojvZYlgAqVeqBvFcLoF4J3", "z7HIEgV6NC3", "WxYOl0mgWg7jzfrY8MiYRxzCEbOVsE5E", "Fx", "GTrmlcJrnfi84XLQulxC5fcTBIr6OicG"};
        A04();
        A02 = C2237nR.class.getSimpleName();
        A04 = new AtomicInteger(0);
        A03 = new HashMap();
    }

    public C2237nR() {
    }

    public static /* synthetic */ String A00() {
        String r3 = A02;
        if (A01[0].length() != 25) goto L5;
        A01[5] = "AE0Gj58Mw00GT5T1b1OvPEW6lBfcUrG3";
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static /* synthetic */ Map A02() {
        Map<String, Integer> r3 = A03;
        if (A01[2].charAt(23) == '7') goto L7;
        String[] r4 = A01;
        r4[1] = "kE3yWNDHHw7";
        r4[4] = "pIXzG0En7nL";
        return r3;
    L7:
        throw new RuntimeException();
    }

    public static /* synthetic */ AtomicInteger A03() {
        return A04;
    }

    public static void A05(C2097lA r3) {
        if (A0C(r3) == false) goto L6;
        return;
    L6:
        monitor-enter(C2237nR.class);
    L15:
        th = move-exception;
        throw th;
    L8:
        if (A04.get() == 0) goto L11;
        monitor-exit(C2237nR.class);     // Catch: Throwable -> L15
        return;
    L11:
        A04.set(1);     // Catch: Throwable -> L15
        monitor-exit(C2237nR.class);     // Catch: Throwable -> L15
        ExecutorC2433qh.A06.execute(new C0934Gk(r3));
    }

    public static /* synthetic */ void A07(C2097lA r3, InterfaceC1503bQ r4, Map r5) throws JSONException {
        A06(r3, r4, r5);
    }

    public static void A08(C2097lA r6, String r7) {
        if (A0C(r6) == false) goto L6;
        return;
    L6:
        monitor-enter(C2237nR.class);
    L21:
        th = move-exception;
        throw th;
    L8:
        if (A04.get() != 2) goto L10;
        SharedPreferences r3 = r6.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(116, 31, 104), r6), 0);     // Catch: Throwable -> L21
        int value = r3.getInt(r7, 0) + 1;     // Catch: Throwable -> L21
        r3.edit().putInt(r7, value).apply();     // Catch: Throwable -> L21
    L14:
        if (r6.A05().AB6() == false) goto L16;
        String r4 = A01(43, 22, 42) + r7 + A01(0, 13, 4) + value;     // Catch: Throwable -> L21
    L16:
        monitor-exit(C2237nR.class);     // Catch: Throwable -> L21
        return;
    L10:
        if (A03.containsKey(r7) == false) goto L18;
        int r5 = A03.get(r7).intValue();     // Catch: Throwable -> L21
    L12:
        value = r5 + 1;     // Catch: Throwable -> L21
        A03.put(r7, Integer.valueOf(value));     // Catch: Throwable -> L21
        goto L14
    L18:
        r5 = 0;
        goto L12
    }

    public static void A09(C2097lA r3, String r4) {
        if (A0C(r3) == false) goto L5;
        return;
    L5:
        ExecutorC2433qh.A06.execute(new C0933Gj(r3, r4));
    }

    public static boolean A0B(double r5, int r7) {
        if (r7 > 0) goto L5;
        return true;
    L5:
        if (r5 < (1.0d / ((double) r7))) goto L7;
        return true;
    L7:
        return false;
    }

    public static boolean A0C(C2097lA r3) {
        if (r3.A05().AB6() == false) goto L7;
        return false;
    L7:
        if (AbstractC2207mx.A0U(r3) == true) goto L11;
        return true;
    L11:
        return A0B(r3.A09().A00(), AbstractC2207mx.A0C(r3));
    }
}
