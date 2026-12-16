package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2154m6 {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;
    public static final AtomicBoolean A03 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A00 = new byte[]{19, 39, 90, 78, 81, 73, 40, 84, 83, 75, 78, 76, 40, 85, 75, 89, 86, 80, 75, 7, 58, 43, 50, 7, 73, 92, 80, 83, 91, 7, 77, 86, 89, 7, 95, 31, 29, 14, 33, 21, 24, 16, 43, 32, 37, 28, 17, -34, 10, 16, 7, -1, -69, 9, 10, 15, -69, -4, -1, -1, -69, 11, -4, 13, -4, 8, 0, 15, 0, 13, -43, -82, -81, -84, -65, -79, 41, 81, 89, 80, 69, 88, 83, 86, -3, 27, 36, 47, 35, 37, 42, 31, 37, 36, 7, -24, -6, -2, 13, 8, -4, 16, 6, 23, 2, 59, 74, 74, 57, 77, 78, 59, 76, 78, 63, 62, 57, 76, 63, 59, 77, 73, 72, 43, 62, 50, 53, 45, 40, 61, 66, 57, 46, 10, 11, 8, 27, 13, 5, 28, 7, 18, 27, 11, 69, 67, 76, 67, 80, 71, 65, 52, 60, 60, 52, 57, 50, 44, 64, 49, 56, 65, 75, 55, 60, 61, 58, 77, 63, 63, 57, 58, 68, 61, 81, 91, 71, 77, 85, 93, 38, 27, 31, 23, 44, 33, 32, 23, 17, 33, 24, 24, 37, 23, 38, 59, 52, 49, 52, 53, 61, 52};
    }

    static {
        A01 = new String[]{"Zl9Gy", "71kQi3IibsstuH4HIc9NqplK3KKhyeB5", "mg3crekamZV3aPoxR2E4kv0bqU3kjrTA", "tDWcsuqYwEAdFujtzhVkOh2ka7NI4A0", "PNHzgcYnRnalJ1JX3eWvzB80MfZWvl", "qlQSSPcQAlkQmsVxSKI5q3x7hOoP3mTT", "zrCnzE5ZwKYUMsAQc774FEfNlTnoEqKy", "Bh9hDulTgnsRRUxUYqeR6BXC7"};
        A06();
        A02 = C2154m6.class.getSimpleName();
        A03 = new AtomicBoolean();
    }

    public C2154m6() {
    }

    public static int A00() {
        return TimeZone.getDefault().getOffset(new Date().getTime());
    }

    public static long A01(C2097lA r9, String r10) {
        PackageManager r3 = r9.getPackageManager();     // Catch: Exception -> L8
        if (r3 == null) goto L7;
        return new File(r3.getApplicationInfo(r10, 0).publicSourceDir).length();
    L7:
        return -1;
    L8:
        e = move-exception;
        if (A01[3].length() != 31) goto L12;
        String[] r4 = A01;
        r4[2] = "oe4F4jbO0w2iVgNeZk473rpjN0tMfGSd";
        r4[1] = "Wn3TxTRecHzs8MsCsRbpFUd8m0ZaHJcx";
        if (A03.compareAndSet(false, true) == false) goto L16;
        InterfaceC2127le r5 = r9.A08();
        int r6 = AbstractC2128lf.A1E;
        C2129lg r7 = new C2129lg(e);
        r5.ABz(A02(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), r6, r7);
    L16:
        return -1;
    L12:
        throw new RuntimeException();
    }

    public static String A03(Context r3) {
        Field buildType = Class.forName(r3.getPackageName() + A02(0, 12, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)).getDeclaredField(A02(37, 10, 99));     // Catch: Exception -> L4
        return (String) buildType.get(null);
    L5:
        return A02(94, 3, 80);
    }

    public static String A04(Context r3) {
        Field buildType = Class.forName(r3.getPackageName() + A02(0, 12, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)).getDeclaredField(A02(71, 5, 1));     // Catch: Exception -> L4
        return String.valueOf(buildType.getBoolean(null));
    L5:
        return A02(94, 3, 80);
    }

    public static String A05(C2097lA r5, String r6) {
        JSONObject r3 = new JSONObject();
        String r4 = String.valueOf(A08());
        A07(r5, r3, A02(WebmConstants.MkvEbmlElement.TRACK_ENTRY, 6, 127), r4);
        String r7 = String.valueOf(A01(r5, r6));
        A07(r5, r3, A02(97, 8, 52), r7);
        String r8 = String.valueOf(A00());
        A07(r5, r3, A02(180, 15, 73), r8);
        String r9 = String.valueOf(AbstractC2334p3.A00(r5));
        A07(r5, r3, A02(105, 18, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), r9);
        String r10 = String.valueOf(A09(r5));
        A07(r5, r3, A02(WebmConstants.MkvEbmlElement.BLOCK, 13, 111), r10);
        A07(r5, r3, A02(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 11, 61), A04(r5));
        A07(r5, r3, A02(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 10, 96), A03(r5));
        return r3.toString();
    }

    public static void A07(C2097lA r3, JSONObject r4, String r5, String r6) {
        r4.put(r5, r6);     // Catch: JSONException -> L3
        return;
    L3:
        e = move-exception;
        if (r3.A05().AB6() == false) goto L11;
        Log.e(A02, A02(47, 24, 50), e);
        return;
    }

    public static boolean A08() {
        String r3 = Build.FINGERPRINT;
        String r4 = A02(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        if (r3.contains(r4) == false) goto L5;
    L26:
        return true;
    L5:
        if (Build.FINGERPRINT.startsWith(A02(195, 7, 93)) == true) goto L26;
        String r5 = Build.MODEL;
        String r6 = A02(151, 10, 100);
        boolean r7 = r5.contains(r6);
        String[] r8 = A01;
        String r9 = r8[2];
        String r10 = r8[1];
        if (r9.charAt(18) == r10.charAt(18)) goto L13;
        String[] r11 = A01;
        r11[2] = "pyp5tHHiNqtWEHhOUDcaxWXpzbT8klnO";
        r11[1] = "oLUMgMxReJrH8Y2AxnJ9tXY49GWGMSpB";
        if (r7 == true) goto L26;
        String r12 = Build.MODEL;
        if (A01[3].length() != 31) goto L13;
        A01[3] = "kPRAmUopJCVKL3kgnj9rN6E7NTwJXhY";
        if (r12.contains(A02(76, 8, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)) == true) goto L26;
        if (Build.MODEL.contains(A02(12, 25, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE)) == true) goto L26;
        if (Build.MANUFACTURER.contains(A02(84, 10, 77)) == true) goto L26;
        if (Build.BRAND.startsWith(r4) == false) goto L25;
        if (Build.DEVICE.startsWith(r4) == true) goto L26;
    L25:
        if (r6.equals(Build.PRODUCT) == true) goto L26;
        return false;
    L13:
        throw new RuntimeException();
    }

    public static boolean A09(Context r3) {
        if ((r3.getApplicationInfo().flags & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
