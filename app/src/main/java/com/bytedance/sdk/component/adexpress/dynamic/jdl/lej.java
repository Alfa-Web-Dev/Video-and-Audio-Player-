package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    public lej() {
    }

    public JSONObject qam(List<com.bytedance.sdk.component.adexpress.dynamic.sh.sh.qam> r4, int r5, JSONObject r6) {
        if (r4 != null) goto L5;
    L23:
        return null;
    L5:
        if (r4.size() <= 0) goto L23;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.sh.qam> r7 = r4.iterator();
    L9:
        if (r7.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.dynamic.sh.sh.qam r3 = r7.next();
        if (r3 == null) goto L9;
        if (r3.qam != r5) goto L9;
    L16:
        if (r3 != null) goto L18;
        return null;
    L18:
        JSONObject r8 = r3.nf;
        if (r8 != null) goto L22;
        return null;
    L22:
        return qam(r8, r6);
    L15:
        r3 = null;
        goto L16
    }

    private static JSONObject qam(JSONObject r8, JSONObject r9) {
        JSONObject r3 = new JSONObject();
        JSONObject r4 = r8.optJSONObject("customComponentDefaultValues");     // Catch: JSONException -> L7
        JSONObject r5 = r8.optJSONObject("values");     // Catch: JSONException -> L7
        Iterator<String> r6 = r5.keys();     // Catch: JSONException -> L7
    L5:
        if (r6.hasNext() == false) goto L9;
        String r7 = r6.next();     // Catch: JSONException -> L7
        r4.put(r7, r5.opt(r7));     // Catch: JSONException -> L7
        goto L5
    L9:
        Iterator<String> r10 = r8.keys();     // Catch: JSONException -> L7
    L11:
        if (r10.hasNext() == false) goto L18;
        String r11 = r10.next();     // Catch: JSONException -> L7
        if (TextUtils.equals(r11, "customComponentDefaultValues") == true) goto L11;
        if (TextUtils.equals(r11, "values") == true) goto L16;
        r3.put(r11, r8.opt(r11));     // Catch: JSONException -> L7
        goto L11
    L16:
        r3.put(r11, r4);     // Catch: JSONException -> L7
        goto L11
    L18:
        r3.put("type", "vessel");     // Catch: JSONException -> L7
        JSONObject r12 = r9.optJSONObject("values");     // Catch: JSONException -> L7
        JSONObject r13 = r3.optJSONObject("values");     // Catch: JSONException -> L7
        if (r12 == null) goto L28;
        if (r13 == null) goto L28;
        Iterator<String> r14 = r12.keys();     // Catch: JSONException -> L7
    L22:
        if (r14.hasNext() == false) goto L28;
        String r15 = r14.next();     // Catch: JSONException -> L7
        if ("clickArea".equals(r15) == true) goto L22;
        r13.put(r15, r12.opt(r15));     // Catch: JSONException -> L7
    L28:
        return r3;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "ePs+gQyxSsiNWthTiR+0BVrgLJIGrg==", "Vus/kgaffNSURdp+gxywJ1XrI4EvvXDIlV4=", 84);
        return r3;
    }
}
