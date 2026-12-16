package com.bytedance.sdk.component.qam;

import android.text.TextUtils;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class bb {
    private static boolean qam;

    static String qam(Throwable r5) {
        JSONObject r3 = new JSONObject();
        if ((r5 instanceof rmk) == false) goto L5;
        int r4 = ((rmk) r5).qam;
    L19:
        r3.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r4);     // Catch: JSONException -> L11
        r3.put("__code", r4);     // Catch: JSONException -> L11
        if (r5 != null) goto L9;
    L13:
        String r6 = "";
    L14:
        r3.put("__msg", r6);     // Catch: JSONException -> L11
        return r3.toString();
    L9:
        if (r5.getMessage() == null) goto L13;
        r6 = r5.getMessage();     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "aOs/nAKwYN2FYtJRnBSy", "XOs5sBGuZtWyT8RNgx+zLQ==", 27);
        return "{\"code\":" + r4 + ",\"__code\":" + r4 + ",\"__msg\":\"unknown json error\"}";
    L5:
        r4 = 0;
        goto L19
    }

    static String qam(String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return "{\"code\":1,\"__code\":1,\"__msg\":\"Success\"}";
    L7:
        if (qam == false) goto L10;
        if (r4 == true) goto L10;
        String r5 = r3.substring(1, r3.length() - 1);
    L11:
        String r6 = "{\"code\":1,\"__code\":1,\"__msg\":\"Success\",\"__data\":".concat(String.valueOf(r3));
        if (r5.isEmpty() == true) goto L16;
        return r6 + "," + r5 + "}";
    L16:
        return r6 + "}";
    L10:
        r5 = "";
        goto L11
    }

    static String qam() {
        return "";
    }

    static void qam(boolean r3) {
        qam = r3;
    }
}
