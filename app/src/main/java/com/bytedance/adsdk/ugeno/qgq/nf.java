package com.bytedance.adsdk.ugeno.qgq;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static void qam(JSONObject r3, JSONObject r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L18;
        Iterator<String> r5 = r3.keys();
    L7:
        if (r5.hasNext() == false) goto L19;
        String r6 = r5.next();
        r4.put(r6, r3.opt(r6));     // Catch: JSONException -> L12
        goto L7
    L19:
        return;
    L18:
        return;
    }

    public static JSONObject qam(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == false) goto L9;
    L7:
        return r4;
    L9:
        return new JSONObject(r3);
    }

    public static JSONArray qam(JSONObject r3, String r4, JSONArray r5) {
        if (TextUtils.isEmpty(r4) == false) goto L9;
    L7:
        return r5;
    L9:
        return new JSONArray(com.bytedance.adsdk.ugeno.sh.nf.qam(r4, r3));
    }

    public static JSONArray qam(String r3, JSONArray r4) {
        return qam(null, r3, r4);
    }

    public static void qam(JSONArray r3, JSONArray r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length() <= 0) goto L19;
        if (r3 != null) goto L8;
        r3 = new JSONArray();
    L8:
        int r5 = 0;
    L10:
        if (r5 >= r4.length()) goto L20;
        Object r6 = r4.opt(r5);
        if (r6 == null) goto L14;
        r3.put(r6);
    L14:
        r5 = r5 + 1;
        goto L10
    L20:
        return;
    }
}
