package com.bytedance.adsdk.qam.nf.nf.qam;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ev implements com.bytedance.adsdk.qam.nf.nf.qam {
    private final String qam;

    public ev(String r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return this.qam;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r4) {
        if (r4 != null) goto L5;
    L11:
        return null;
    L5:
        if (r4.size() <= 0) goto L11;
        Object r5 = qam(this.qam, r4.get("default_key"));
        if (r5 != JSONObject.NULL) goto L10;
        return null;
    L10:
        return r5;
    }

    public String toString() {
        return "VariableNode [literals=" + this.qam + "]";
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.wc.lej;
    }

    public Object qam(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return qam(r3.split("\\."), 0, r4);
    }

    private Object qam(String[] r6, int r7, JSONObject r8) {
        if (r6 != null) goto L5;
    L35:
        return null;
    L5:
        if (r6.length <= 0) goto L35;
        if (r7 >= r6.length) goto L35;
        if (r8 == null) goto L35;
        String r3 = r6[r7];
        int r4 = r3.indexOf("[");
        int r5 = r3.indexOf("]");
        if (r4 < 0) goto L22;
        if (r5 < 0) goto L22;
        if (r4 > r5) goto L22;
        String r9 = r3.substring(0, r4);
        int r10 = Integer.parseInt(r3.substring(r4 + 1, r5));     // Catch: NumberFormatException -> L21
        Object r11 = r8.opt(r9);
        if ((r11 instanceof JSONArray) == false) goto L20;
        Object r12 = ((JSONArray) r11).opt(r10);
    L24:
        if (r7 != (r6.length - 1)) goto L27;
        return r12;
    L27:
        if ((r12 instanceof String) == false) goto L32;
        return qam(r6, r7 + 1, new JSONObject((String) r12));
    L30:
        return r12;
    L32:
        if ((r12 instanceof JSONObject) == false) goto L35;
        return qam(r6, r7 + 1, (JSONObject) r12);
    L20:
        r12 = null;
    L21:
        return null;
    L22:
        r12 = r8.opt(r3);
        goto L24
    }
}
