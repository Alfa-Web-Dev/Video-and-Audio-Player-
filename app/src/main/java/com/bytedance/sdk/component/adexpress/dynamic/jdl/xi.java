package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xi {
    public static String nf(String r3, String r4) {
        if (com.bytedance.sdk.component.adexpress.sh.nf() == false) goto L10;
        if (r3.indexOf(46) >= 0) goto L8;
        r3 = r3 + ".png";
    L8:
        return r4 + "static/images/" + r3;
    L10:
        return qam.qam(r3);
    }

    public static void qam(String r3, JSONObject r4) {
        JSONObject r5 = com.bytedance.sdk.component.adexpress.nf.aww(r3);
        if (r5 == null) goto L12;
        if (r4 != null) goto L7;
        r4 = new JSONObject();
    L7:
        JSONObject r6 = r5.optJSONObject("values");
        if (r6 != null) goto L10;
        return;
    L10:
        qam(r6, r4);
        return;
    }

    public static JSONObject qam(String r3, JSONObject r4, JSONObject r5) {
        JSONObject r6 = com.bytedance.sdk.component.adexpress.nf.aww(r3);
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r4 != null) goto L9;
        r4 = new JSONObject();
    L9:
        return qam(new JSONObject[]{r5, r6.optJSONObject("themeValues"), r4});
    }

    private static void qam(JSONObject r6, JSONObject r7) {
        if (r7 != null) goto L4;
        r7 = new JSONObject();
    L4:
        if (r6 == null) goto L15;
        Iterator<String> r3 = r6.keys();
    L8:
        if (r3.hasNext() == false) goto L23;
        String r4 = r3.next();
        if (r7.has(r4) == true) goto L8;
        r7.put(r4, r6.opt(r4));     // Catch: JSONException -> L13
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f/cjlA61aveBWMRYniS0IVf9", "TuAkmg2WesiO", 65);
        goto L8
    L23:
        return;
    }

    public static JSONObject qam(JSONObject... r10) {
        JSONObject r3 = new JSONObject();
        int r4 = r10.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L15;
        JSONObject r6 = r10[r5];
        if (r6 == null) goto L14;
        Iterator<String> r7 = r6.keys();
    L8:
        if (r7.hasNext() == false) goto L14;
        String r8 = r7.next();
        r3.put(r8, r6.opt(r8));     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f/cjlA61aveBWMRYniS0IVf9", "TuAkmg0=", 84);
    L14:
        r5 = r5 + 1;
        goto L3
    L15:
        return r3;
    }

    public static String qam(String r3) {
        JSONObject r4 = com.bytedance.sdk.component.adexpress.nf.aww(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        JSONObject r5 = r4.optJSONObject("values");
        if (r5 != null) goto L9;
        return null;
    L9:
        return r5.optString("data");
    }

    public static String qam(String r3, String r4) {
        JSONObject r5 = com.bytedance.sdk.component.adexpress.nf.aww(r3);
        if (r5 != null) goto L5;
        return null;
    L5:
        JSONObject r6 = r5.optJSONObject("values");
        if (r6 != null) goto L9;
        return null;
    L9:
        return r6.optString(r4);
    }

    public static JSONObject qam(JSONArray r3) {
        if (r3 != null) goto L5;
    L12:
        return null;
    L5:
        if (r3.length() <= 0) goto L12;
        JSONObject r4 = r3.optJSONObject(0);
        if (r4 != null) goto L11;
        return null;
    L11:
        return r4.optJSONObject("values");
    }
}
