package com.mbridge.msdk.foundation.tools;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.unification.sdk.InitializationStatus;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d0 {
    public static String a(int r6, int r7, int r8, int r9, int r10) {
        JSONObject r3 = new JSONObject();
        r3.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, 0);     // Catch: Throwable -> L5 Exception -> L7
        r3.put(PglCryptUtils.KEY_MESSAGE, InitializationStatus.SUCCESS);     // Catch: Throwable -> L5 Exception -> L7
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L5 Exception -> L7
        r4.put("rotateAngle", r6);     // Catch: Throwable -> L5 Exception -> L7
        JSONObject r11 = new JSONObject();     // Catch: Throwable -> L5 Exception -> L7
        r11.put("left", r7);     // Catch: Throwable -> L5 Exception -> L7
        r11.put("right", r8);     // Catch: Throwable -> L5 Exception -> L7
        r11.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, r9);     // Catch: Throwable -> L5 Exception -> L7
        r11.put("bottom", r10);     // Catch: Throwable -> L5 Exception -> L7
        r4.put("cutoutInfo", r11);     // Catch: Throwable -> L5 Exception -> L7
        r3.put("data", r4);     // Catch: Throwable -> L5 Exception -> L7
    L17:
    L16:
        return r3.toString();
    L5:
        th = move-exception;
        q0.b("JSONUtils", th.getMessage());
        r3.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, 1);     // Catch: JSONException -> L13
        r3.put(PglCryptUtils.KEY_MESSAGE, "Fail");     // Catch: JSONException -> L13
    L13:
        e = move-exception;
        q0.b("JSONUtils", e.getMessage());
    L7:
        e = move-exception;
        q0.b("JSONUtils", e.getMessage());     // Catch: Throwable -> L5
        goto L17
    }

    public static ArrayList<String> a(JSONArray r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length();
        ArrayList<String> r5 = new ArrayList(r3);
        int r6 = 0;
    L4:
        if (r6 >= r3) goto L6;
        r5.add(r4.optString(r6));
        r6 = r6 + 1;
        goto L4
    L6:
        return r5;
    L7:
        return null;
    }
}
