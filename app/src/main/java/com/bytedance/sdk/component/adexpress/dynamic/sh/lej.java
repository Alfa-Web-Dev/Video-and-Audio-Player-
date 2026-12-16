package com.bytedance.sdk.component.adexpress.dynamic.sh;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private JSONObject nf;
    private HashMap<String, Object> qam;

    public lej(JSONObject r3) {
        this.qam = new HashMap();
        this.nf = r3;
    }

    public boolean nf(String r3) {
        return this.qam.containsKey(r3);
    }

    public Object qam(String r3) {
        if (this.qam.containsKey(r3) == true) goto L5;
        return null;
    L5:
        return this.qam.get(r3);
    }

    public void qam() {
        Iterator<String> r3 = this.nf.keys();
    L4:
        if (r3.hasNext() == false) goto L62;
        String r4 = r3.next();
        Object r5 = this.nf.opt(r4);
        int r6 = 0;
        if (TextUtils.equals("image", r4) == true) goto L8;
        if (TextUtils.equals("dynamic_creative", r4) == true) goto L21;
        if ((r5 instanceof JSONObject) == true) goto L55;
        this.qam.put(r4, r5);
        if ((r5 instanceof String) == false) goto L4;
        this.qam.put(r4, r5);
        goto L4
    L55:
        JSONObject r7 = (JSONObject) r5;
        Iterator<String> r8 = r7.keys();
    L57:
        if (r8.hasNext() == false) goto L4;
        String r9 = r8.next();
        Object r10 = r7.opt(r9);
        this.qam.put(r4 + "." + r9, r10);
        goto L57
    L21:
        if ((r5 instanceof String) == false) goto L4;
        JSONObject r11 = new JSONObject((String) r5);     // Catch: JSONException -> L35
        Iterator<String> r12 = r11.keys();     // Catch: JSONException -> L35
    L24:
        if (r12.hasNext() == false) goto L4;
        String r13 = r12.next();     // Catch: JSONException -> L35
        Object r14 = r11.opt(r13);     // Catch: JSONException -> L35
        if ((r14 instanceof JSONArray) == false) goto L38;
        if (TextUtils.equals(r13, "short_phrase") == true) goto L38;
        if (TextUtils.equals(r13, "long_phrase") == true) goto L38;
        int r15 = 0;
    L33:
        if (r15 >= ((JSONArray) r14).length()) goto L24;
        this.qam.put(r4 + "." + r13 + "." + r15, ((JSONArray) r14).opt(r15));     // Catch: JSONException -> L35
        r15 = r15 + 1;     // Catch: JSONException -> L35
    L38:
        if ((r14 instanceof JSONObject) == false) goto L46;
        if (TextUtils.equals(r13, "coupon") == false) goto L46;
        Iterator<String> r16 = ((JSONObject) r14).keys();     // Catch: JSONException -> L35
    L43:
        if (r16.hasNext() == false) goto L24;
        String r17 = r16.next();     // Catch: JSONException -> L35
        Object r18 = ((JSONObject) r14).opt(r17);     // Catch: JSONException -> L35
        this.qam.put(r4 + "." + r13 + "." + r17, r18);     // Catch: JSONException -> L35
    L46:
        if ((r14 instanceof JSONObject) == false) goto L50;
        if (TextUtils.equals(r13, "live_room_data") == false) goto L50;
        qam(r4, r13, r14);     // Catch: JSONException -> L35
    L50:
        this.qam.put(r4 + "." + r13, r14);     // Catch: JSONException -> L35
    L35:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auSST9ZJhQel", "S+8/hgauStWFS8NUmhQ=", 79);
        goto L4
    L8:
        if ((r5 instanceof JSONArray) == false) goto L4;
    L9:
        JSONArray r19 = (JSONArray) r5;
        if (r6 >= r19.length()) goto L4;
        JSONObject r20 = r19.optJSONObject(r6);
        if (r20 == null) goto L17;
        Iterator<String> r21 = r20.keys();
    L15:
        if (r21.hasNext() == false) goto L17;
        String r22 = r21.next();
        Object r23 = r20.opt(r22);
        this.qam.put(r4 + "." + r6 + "." + r22, r23);
    L17:
        r6 = r6 + 1;
        goto L9
    }

    private void qam(String r12, String r13, Object r14) {
        JSONObject r15 = (JSONObject) r14;
        Iterator<String> r3 = r15.keys();
    L4:
        if (r3.hasNext() == false) goto L18;
        String r4 = r3.next();
        Object r5 = r15.opt(r4);
        if ((r5 instanceof JSONArray) == false) goto L17;
        if (TextUtils.equals(r4, "product_infos") == false) goto L17;
        int r6 = 0;
    L10:
        JSONArray r7 = (JSONArray) r5;
        if (r6 >= r7.length()) goto L4;
        JSONObject r8 = r7.optJSONObject(r6);
        Iterator<String> r9 = r8.keys();
    L14:
        if (r9.hasNext() == false) goto L16;
        String r10 = r9.next();
        Object r11 = r8.opt(r10);
        this.qam.put(r12 + "." + r13 + "." + r4 + "." + r6 + "." + r10, r11);
        goto L14
    L16:
        r6 = r6 + 1;
    L17:
        this.qam.put(r12 + "." + r13 + "." + r4, r5);
        goto L4
    }
}
