package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cd implements rmk {
    public cd() {
    }

    public Boolean nf(JSONObject r3, Object[] r4) {
        if (r4 == null) goto L28;
        if (r4.length <= 0) goto L28;
        boolean r5 = false;
        Object r6 = r4[0];
        if (r6 != null) goto L10;
        return Boolean.TRUE;
    L10:
        if ((r6 instanceof String) == false) goto L14;
        return Boolean.valueOf(TextUtils.isEmpty((String) r6));
    L14:
        if ((r6 instanceof Boolean) == true) goto L26;
        if ((r6 instanceof Number) == true) goto L26;
        if ((r6 instanceof JSONArray) == false) goto L28;
        if (((JSONArray) r6).length() != 0) goto L24;
        r5 = true;
    L24:
        return Boolean.valueOf(r5);
    L26:
        return Boolean.FALSE;
    L28:
        return Boolean.TRUE;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
