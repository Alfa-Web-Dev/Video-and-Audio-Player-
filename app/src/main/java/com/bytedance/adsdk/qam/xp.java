package com.bytedance.adsdk.qam;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xp implements rmk {
    public xp() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length < 2) goto L15;
        Object r5 = r4[0];
        Object r6 = r4[1];
        if ((r5 instanceof JSONArray) == true) goto L8;
        return null;
    L8:
        if ((r6 instanceof Integer) == false) goto L17;
        JSONArray r7 = (JSONArray) r5;
        if (r7.length() > 0) goto L12;
        return null;
    L12:
        return r7.opt(((Integer) r6).intValue() % r7.length());
    L17:
        return null;
    L15:
        return null;
    }
}
