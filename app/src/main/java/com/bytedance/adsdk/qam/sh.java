package com.bytedance.adsdk.qam;

import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements rmk {
    public sh() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length <= 0) goto L13;
        String r5 = String.valueOf(r4[0]);
        if (TextUtils.isEmpty(r5) == false) goto L11;
        return null;
    L11:
        return Uri.decode(r5);
    L13:
        return null;
    }
}
