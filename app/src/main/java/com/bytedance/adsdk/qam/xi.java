package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xi implements rmk {
    public xi() {
    }

    public String nf(JSONObject r5, Object[] r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.length < 2) goto L28;
        String r3 = String.valueOf(r6[0]);
        if (TextUtils.isEmpty(r3) == false) goto L25;
        return null;
    L25:
        JSONObject r4 = new JSONObject(r3);     // Catch: JSONException -> L24
        String r7 = String.valueOf(r6[1]);     // Catch: JSONException -> L24
        if (TextUtils.isEmpty(r7) == false) goto L13;
        return null;
    L13:
        Object r8 = com.bytedance.adsdk.qam.nf.qam.qam(r7).qam(r4);     // Catch: JSONException -> L24
        if (r8 == null) goto L21;
        if (TextUtils.isEmpty(String.valueOf(r8)) == true) goto L21;
        return String.valueOf(r8);
    L21:
        if (r6.length >= 3) goto L23;
        return null;
    L23:
        return String.valueOf(r6[2]);
    L29:
        return null;
    L28:
        return null;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
