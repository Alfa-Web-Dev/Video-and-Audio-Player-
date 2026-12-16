package com.bytedance.adsdk.qam;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements rmk {
    public qam() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r9, Object[] r10) {
        if (r10 != null) goto L4;
        return null;
    L4:
        if (r10.length != 2) goto L29;
        JSONArray r11 = new JSONArray();
        JSONArray r3 = qam(r10[0]);     // Catch: Throwable -> L23
        if (r3 == null) goto L20;
        int r12 = Integer.parseInt(String.valueOf(r10[1]));     // Catch: Throwable -> L23
        int r4 = 0;
    L11:
        if (r4 >= r3.length()) goto L20;
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L23
        JSONArray r6 = new JSONArray();     // Catch: Throwable -> L23
        int r7 = 0;
    L14:
        if (r7 >= r12) goto L18;
        int r8 = r4 + r7;     // Catch: Throwable -> L23
        if (r8 >= r3.length()) goto L18;
        r6.put(r3.opt(r8));     // Catch: Throwable -> L23
        r7 = r7 + 1;     // Catch: Throwable -> L23
    L18:
        r5.put("$chunk", r6);     // Catch: Throwable -> L23
        r11.put(r5);     // Catch: Throwable -> L23
        r4 = r4 + r12;
    L20:
        return r11;
    L29:
        return null;
    }

    private JSONArray qam(Object r5) {
        if ((r5 instanceof JSONArray) == true) goto L5;
        if (r5 != null) goto L8;
    L17:
        return new JSONArray(String.valueOf(r5));
    L15:
        return null;
    L8:
        if (r5.getClass().isArray() == false) goto L17;
        JSONArray r3 = new JSONArray();
        Object[] r6 = (Object[]) r5;
        int r4 = r6.length;
        int r7 = 0;
    L10:
        if (r7 >= r4) goto L12;
        r3.put(r6[r7]);
        r7 = r7 + 1;
        goto L10
    L12:
        return r3;
    L5:
        return (JSONArray) r5;
    }
}
