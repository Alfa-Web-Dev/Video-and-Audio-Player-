package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class no implements rmk {
    public no() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r4, Object[] r5) {
        if (r5 != null) goto L5;
    L16:
        return null;
    L5:
        if (r5.length <= 0) goto L16;
        int r3 = 0;
    L9:
        if (r3 >= r5.length) goto L16;
        String r6 = String.valueOf(r5[r3]);
        if (TextUtils.isEmpty(r6) == true) goto L15;
        if (TextUtils.equals(r6, "null") == true) goto L15;
        return r6;
    L15:
        r3 = r3 + 1;
        goto L9
    }
}
