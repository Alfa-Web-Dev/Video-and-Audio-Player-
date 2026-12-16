package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class as implements rmk {
    public as() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r4, Object[] r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length != 0) goto L23;
        String r3 = String.valueOf(r5[2]);
        String r6 = String.valueOf(r5[1]);
        String r7 = String.valueOf(r5[0]);
        if (TextUtils.isEmpty(r7) == true) goto L19;
        if (r4 == null) goto L19;
        JSONObject r8 = r4.optJSONObject("i18n");
        if (r8 == null) goto L19;
        JSONObject r9 = r8.optJSONObject(r6);
        if (r9 == null) goto L19;
        String r10 = r9.optString(r7);
        if (TextUtils.isEmpty(r10) == true) goto L19;
        return r10;
    L19:
        return r3;
    L23:
        return null;
    }
}
