package com.bytedance.adsdk.qam;

import java.math.BigDecimal;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nih implements rmk {
    public nih() {
    }

    public String nf(JSONObject r7, Object[] r8) {
        if (r8 != null) goto L16;
        return "";
    L16:
        if (r8.length < 2) goto L18;
        Object r9 = r8[0];     // Catch: Throwable -> L15
        Object r10 = r8[1];     // Catch: Throwable -> L15
        if ((r9 instanceof String) == true) goto L10;
        if ((r9 instanceof Number) == true) goto L10;
        return "";
    L10:
        if ((r10 instanceof String) == false) goto L20;
        return com.bytedance.adsdk.ugeno.lej.nf.qam(new BigDecimal(String.valueOf(r9)), (String) r10, Locale.getDefault(), 2, 1, 2);
    L20:
        return "";
    L18:
        return "";
    L21:
        return "";
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
