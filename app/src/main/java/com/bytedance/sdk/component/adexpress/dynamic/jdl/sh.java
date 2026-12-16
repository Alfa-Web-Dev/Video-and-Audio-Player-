package com.bytedance.sdk.component.adexpress.dynamic.jdl;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static JSONObject qam(JSONObject r6, JSONObject r7) {
        JSONObject r3 = new JSONObject();
        if (r7 != null) goto L5;
    L40:
        return r6;
    L5:
        if (r7.length() <= 0) goto L40;
        if (r6 == null) goto L40;
        Iterator<String> r4 = r6.keys();     // Catch: JSONException -> L21
    L10:
        if (r4.hasNext() == false) goto L30;
        String r5 = r4.next();     // Catch: JSONException -> L21
        Object r8 = r6.opt(r5);     // Catch: JSONException -> L21
        Object r9 = r7.opt(r5);     // Catch: JSONException -> L21
        if (r9 == null) goto L29;
        if (r9 == JSONObject.NULL) goto L29;
        if ((r8 instanceof JSONObject) == false) goto L24;
        if ((r9 instanceof JSONObject) == false) goto L24;
        r3.put(r5, qam((JSONObject) r8, (JSONObject) r9));     // Catch: JSONException -> L21
    L24:
        if ((r8 instanceof JSONArray) == false) goto L28;
        if ((r9 instanceof JSONArray) == false) goto L28;
        r3.put(r5, qam((JSONArray) r8, (JSONArray) r9));     // Catch: JSONException -> L21
    L28:
        r3.put(r5, r9);     // Catch: JSONException -> L21
    L29:
        r3.put(r5, r8);     // Catch: JSONException -> L21
        goto L10
    L30:
        Iterator<String> r10 = r7.keys();     // Catch: JSONException -> L21
    L31:
        if (r10.hasNext() == false) goto L37;
        String r11 = r10.next();     // Catch: JSONException -> L21
        if (r6.has(r11) == true) goto L31;
        r3.put(r11, r7.opt(r11));     // Catch: JSONException -> L21
        goto L31
    L37:
        return r3;
    L21:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f+crkzaoYMuT", "X+sohS65e8CFZdVXiRK0", 44);
        return r3;
    }

    private static JSONArray qam(JSONArray r5, JSONArray r6) {
        if (r6 != null) goto L4;
        return r5;
    L4:
        if (r6.length() <= 0) goto L46;
        if (r5 != null) goto L8;
    L36:
        return null;
    L8:
        if (r5.length() <= 0) goto L36;
        JSONArray r3 = new JSONArray();
        int r4 = 0;
    L38:
        if (r4 >= r5.length()) goto L33;
        Object r7 = r5.opt(r4);     // Catch: JSONException -> L23
        Object r8 = r6.opt(r4);     // Catch: JSONException -> L23
        if (r8 != null) goto L16;
    L31:
        r3.put(r4, r7);     // Catch: JSONException -> L23
    L32:
        r4 = r4 + 1;
        goto L38
    L16:
        if (r8 == JSONObject.NULL) goto L31;
        if ((r7 instanceof JSONObject) == false) goto L26;
        if ((r8 instanceof JSONObject) == false) goto L26;
        r3.put(r4, qam((JSONObject) r7, (JSONObject) r8));     // Catch: JSONException -> L23
    L26:
        if ((r7 instanceof JSONArray) == true) goto L28;
    L30:
        r3.put(r4, r8);     // Catch: JSONException -> L23
        goto L32
    L28:
        if ((r8 instanceof JSONArray) == false) goto L30;
        r3.put(r4, qam((JSONArray) r7, (JSONArray) r8));     // Catch: JSONException -> L23
        goto L32
    L33:
        return r3;
    L23:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX7ApSf0ohw==", "f+crkzaoYMuT", "X+sohS65e8CFYORyojCyOlr3", 75);
        return r3;
    L46:
        return r5;
    }
}
