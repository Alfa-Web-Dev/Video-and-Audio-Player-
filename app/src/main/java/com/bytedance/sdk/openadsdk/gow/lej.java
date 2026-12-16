package com.bytedance.sdk.openadsdk.gow;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.openadsdk.sks.jdl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static volatile JSONObject qam;

    private static boolean lej(JSONArray r9, String r10, String r11, String r12, String r13) {
        if (r9 != null) goto L40;
    L35:
        return false;
    L40:
        if (r9.length() <= 0) goto L35;
        if (TextUtils.isEmpty(r10) == true) goto L35;
        if (TextUtils.isEmpty(r11) == true) goto L35;
        if (TextUtils.isEmpty(r12) == true) goto L35;
        int r3 = 0;
    L14:
        if (r3 >= r9.length()) goto L35;
        JSONObject r4 = r9.optJSONObject(r3);     // Catch: Throwable -> L36
        if (r4 == null) goto L34;
        String r5 = r4.optString("issue_id", "");     // Catch: Throwable -> L36
        String r6 = r4.optString("p", "");     // Catch: Throwable -> L36
        String r7 = r4.optString("c", "");     // Catch: Throwable -> L36
        String r8 = r4.optString(CmcdData.OBJECT_TYPE_MANIFEST, "");     // Catch: Throwable -> L36
        if (TextUtils.isEmpty(r5) == true) goto L25;
        if (TextUtils.equals(r5, r13) == false) goto L25;
        return true;
    L25:
        if (TextUtils.isEmpty(r6) == false) goto L27;
    L29:
        String r14 = r11 + r12;     // Catch: Throwable -> L36
        if (TextUtils.isEmpty(r7) == true) goto L34;
        if (r14.startsWith(r7 + r8) == false) goto L34;
        return true;
    L27:
        if (r10.startsWith(r6) == false) goto L29;
        return true;
    L34:
        r3 = r3 + 1;
        goto L14
    }

    static /* synthetic */ boolean nf(JSONArray r3, String r4, String r5, String r6, String r7) {
        return sh(r3, r4, r5, r6, r7);
    }

    static /* synthetic */ boolean qam(JSONArray r3, String r4, String r5, String r6, String r7) {
        return lej(r3, r4, r5, r6, r7);
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    private static boolean sh(JSONArray r14, String r15, String r16, String r17, String r18) {
        if (r14 != null) goto L70;
    L62:
        return true;
    L70:
        if (r14.length() <= 0) goto L62;
        if (TextUtils.isEmpty(r15) == true) goto L62;
        if (TextUtils.isEmpty(r16) == true) goto L62;
        if (TextUtils.isEmpty(r17) == true) goto L62;
        Integer r3 = null;
        int r6 = 0;
        Integer r4 = null;
        Integer r5 = null;
        ?? r19 = r14;
    L15:
        if (r6 >= r19.length()) goto L51;
        JSONObject r7 = r19.optJSONObject(r6);     // Catch: Throwable -> L66
        if (r7 == null) goto L50;
        String r8 = r7.optString("issue_id", "");     // Catch: Throwable -> L66
        String r9 = r7.optString("p", "");     // Catch: Throwable -> L66
        String r10 = r7.optString("c", "");     // Catch: Throwable -> L66
        String r11 = r7.optString(CmcdData.OBJECT_TYPE_MANIFEST, "");     // Catch: Throwable -> L66
        int r12 = r7.optInt("rate", 10000);     // Catch: Throwable -> L66
        if (TextUtils.isEmpty(r8) == true) goto L28;
        if (TextUtils.equals(r8, r18) == false) goto L50;
        r3 = Integer.valueOf(r12);     // Catch: Throwable -> L63
        goto L50
    L28:
        if (qam(r9, r15) == false) goto L50;
        if (TextUtils.isEmpty(r10) == false) goto L71;
        if (TextUtils.isEmpty(r11) == false) goto L71;
        r5 = Integer.valueOf(r12);     // Catch: Throwable -> L63
    L71:
        if (TextUtils.equals(r10, r16) == false) goto L50;
        if (TextUtils.isEmpty(r11) == false) goto L75;
        r4 = Integer.valueOf(r12);     // Catch: Throwable -> L65
        goto L50
    L75:
        if (TextUtils.equals(r11, r17) == false) goto L50;
        r19 = qam(r12);     // Catch: Throwable -> L65
        return r19;
    L50:
        r6 = r6 + 1;
        r19 = r19;
        goto L15
    L51:
        if (r3 != null) goto L53;
        if (r4 != null) goto L56;
        if (r5 == null) goto L62;
        if (qam(r5.intValue()) == true) goto L62;
        return false;
    L56:
        return qam(r4.intValue());
    L53:
        return qam(r3.intValue());
    }

    public static void qam(final Throwable r9, final String r10, final String r11, final String r12, final int r13) {
        if (r9 == null) goto L20;
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r11) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r12) == true) goto L23;
        final JSONObject r3 = qam();     // Catch: Throwable -> L17
        if (r3 != null) goto L14;
        return;
    L14:
        if (r3.optInt("enable", 0) != 1) goto L25;
        com.bytedance.sdk.openadsdk.rmk.sh.qam("try_catch_monitor", false, new AnonymousClass1(r3, r9, r10, r11, r12, r13));     // Catch: Throwable -> L17
        return;
    L25:
        return;
    L23:
        return;
    L26:
        return;
    }

    public static JSONObject qam() {
        JSONObject r3 = qam;     // Catch: Throwable -> L10
        if (r3 == null) goto L6;
        return r3;
    L6:
        JSONObject r4 = (JSONObject) jdl.qam("try_catch_monitor_config", null, com.bytedance.sdk.openadsdk.sks.nf.qam);     // Catch: Throwable -> L10
        if (r4 == null) goto L9;
        qam = r4;     // Catch: Throwable -> L10
    L9:
        return r4;
    L10:
        return null;
    }

    private static boolean qam(int r7) {
        if (r7 > 0) goto L6;
        return false;
    L6:
        if (r7 < 10000) goto L14;
        return true;
    L14:
        if ((((int) (Math.random() * 10000.0d)) + 1) > r7) goto L12;
        return true;
    L12:
        return false;
    }

    private static boolean qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return false;
    L7:
        if (r4.startsWith(r3) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
