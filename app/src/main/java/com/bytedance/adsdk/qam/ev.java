package com.bytedance.adsdk.qam;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ev implements rmk {
    public ev() {
    }

    public String nf(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length == 0) goto L22;
        Object r5 = r4[0];
        if (r5 != null) goto L10;
        return null;
    L10:
        if ((r5 instanceof String) == false) goto L14;
        return (String) r5;
    L14:
        if ((r5 instanceof Number) == false) goto L18;
        return r5.toString();
    L18:
        if ((r5 instanceof Boolean) == true) goto L20;
        return null;
    L20:
        return r5.toString();
    L22:
        return null;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
