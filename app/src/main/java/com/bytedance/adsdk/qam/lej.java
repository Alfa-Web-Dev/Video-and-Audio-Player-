package com.bytedance.adsdk.qam;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements rmk {
    public lej() {
    }

    public String nf(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length > 0) goto L17;
        return null;
    L17:
        String r5 = String.valueOf(r4[0]);     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r5) == false) goto L15;
        if (r4.length >= 2) goto L13;
        return null;
    L13:
        return String.valueOf(r4[1]);
    L15:
        return new SimpleDateFormat(r5, Locale.getDefault()).format(new Date());
    L21:
        return null;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
