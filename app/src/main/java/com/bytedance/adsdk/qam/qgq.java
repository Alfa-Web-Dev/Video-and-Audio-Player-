package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qgq implements rmk {
    public qgq() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r7, Object[] r8) {
        if (r8 != null) goto L5;
    L18:
        return null;
    L5:
        if (r8.length == 0) goto L18;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L19
        int r4 = r8.length;     // Catch: Throwable -> L19
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L16;
        Object r6 = r8[r5];     // Catch: Throwable -> L19
        if (r6 == null) goto L15;
        if (r3.length() <= 0) goto L14;
        r3.append(".");     // Catch: Throwable -> L19
    L14:
        r3.append(r6);     // Catch: Throwable -> L19
    L15:
        r5 = r5 + 1;     // Catch: Throwable -> L19
        goto L8
    L16:
        return qam(r7, r3.toString());
    }

    private Object qam(JSONObject r3, String r4) {
        if (r3 != null) goto L5;
    L9:
        return null;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        return com.bytedance.adsdk.qam.nf.qam.qam(r4).qam(r3);
    }
}
