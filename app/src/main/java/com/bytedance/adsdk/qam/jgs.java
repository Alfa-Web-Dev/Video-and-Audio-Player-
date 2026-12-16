package com.bytedance.adsdk.qam;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class jgs implements rmk {
    public jgs() {
    }

    public Number nf(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length == 0) goto L33;
        Object r5 = r4[0];
        if (r5 != null) goto L10;
        return null;
    L10:
        if ((r5 instanceof Number) == false) goto L14;
        return (Number) r5;
    L14:
        if ((r5 instanceof Boolean) == false) goto L18;
        return Integer.valueOf(((Boolean) r5).booleanValue() ? 1 : 0);
    L18:
        if ((r5 instanceof String) == false) goto L34;
        String r6 = ((String) r5).trim();     // Catch: NumberFormatException -> L30
        if (r6.equalsIgnoreCase("true") == false) goto L22;
        return null;
    L22:
        if (r6.equalsIgnoreCase("false") == false) goto L25;
        return null;
    L25:
        if (r6.contains(".") == false) goto L29;
        return Double.valueOf(Double.parseDouble(r6));
    L29:
        return Long.valueOf(Long.parseLong(r6));
    L38:
        return null;
    L34:
        return null;
    L33:
        return null;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
