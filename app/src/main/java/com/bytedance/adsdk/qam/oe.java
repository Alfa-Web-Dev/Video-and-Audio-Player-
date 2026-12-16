package com.bytedance.adsdk.qam;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class oe implements rmk {
    public oe() {
    }

    public Boolean nf(JSONObject r3, Object[] r4) {
        if (r4 == null) goto L20;
        if (r4.length < 2) goto L20;
        Object r5 = r4[0];
        Object r6 = r4[1];
        if (r6 != null) goto L10;
        return Boolean.FALSE;
    L10:
        if ((r5 instanceof String) == false) goto L14;
        return Boolean.valueOf(((String) r5).contains(String.valueOf(r6)));
    L14:
        if ((r5 instanceof JSONArray) == false) goto L20;
        JSONArray r7 = (JSONArray) r5;
        if (r7.length() <= 0) goto L20;
        return Boolean.valueOf(qam(r7, r6));
    L20:
        return Boolean.FALSE;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }

    private boolean qam(JSONArray r4, Object r5) {
        int r3 = 0;
    L12:
        if (r3 >= r4.length()) goto L10;
        if (r4.get(r3).equals(r5) == true) goto L7;
        r3 = r3 + 1;
        goto L12
    L7:
        return true;
    L10:
        return false;
    }
}
