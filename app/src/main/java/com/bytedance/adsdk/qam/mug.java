package com.bytedance.adsdk.qam;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class mug implements rmk {
    public mug() {
    }

    public Boolean nf(JSONObject r3, Object[] r4) {
        if (r4 == null) goto L13;
        if (r4.length <= 0) goto L13;
        Double.parseDouble(String.valueOf(r4[0]));     // Catch: NumberFormatException -> L10
        return Boolean.TRUE;
    L11:
        return Boolean.FALSE;
    L13:
        return Boolean.FALSE;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
