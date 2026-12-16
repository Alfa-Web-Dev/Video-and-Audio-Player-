package com.bytedance.adsdk.qam;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qi implements rmk {
    public qi() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r4, Object[] r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r5.length < 2) goto L40;
        int r3 = 0;
        Object r6 = r5[0];
        Object r7 = r5[1];
        if (r6 != null) goto L10;
        return null;
    L10:
        if ((r7 instanceof String) == false) goto L41;
        String r8 = (String) r7;
        StringBuilder r9 = new StringBuilder();
        if ((r6 instanceof JSONArray) == false) goto L21;
        JSONArray r10 = (JSONArray) r6;
    L16:
        if (r3 >= r10.length()) goto L29;
        if (r3 <= 0) goto L19;
        r9.append(r8);
    L19:
        r9.append(String.valueOf(r10.opt(r3)));
        r3 = r3 + 1;
    L29:
        return r9.toString();
    L21:
        if (r6.getClass().isArray() == false) goto L31;
        Object[] r11 = (Object[]) r6;
    L24:
        if (r3 >= r11.length) goto L29;
        if (r3 <= 0) goto L27;
        r9.append(r8);
    L27:
        r9.append(String.valueOf(r11[r3]));
        r3 = r3 + 1;
        goto L24
    L31:
        return String.valueOf(r6);
    L41:
        return null;
    L40:
        return null;
    }
}
