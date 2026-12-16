package com.bytedance.adsdk.qam;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bb implements rmk {
    public bb() {
    }

    private JSONArray nf(Object r6, Object[] r7) {
        JSONArray r8 = (JSONArray) r6;
        Object r3 = null;
        if (r7.length < 2) goto L5;
        Object r4 = r7[1];
    L7:
        if (r7.length < 3) goto L9;
        r3 = r7[2];
    L9:
        int r9 = r8.length();
        if (r4 == null) goto L13;
        int r5 = qam(r4, 0);
        if (r5 < 0) goto L13;
        if (r5 <= r9) goto L16;
        r5 = r9;
    L16:
        if (r3 == null) goto L22;
        int r10 = qam(r3, 0);
        if (r10 < 0) goto L22;
        if (r10 > r9) goto L22;
        r9 = r10;
    L22:
        if (r5 <= r9) goto L24;
        r5 = r9;
    L24:
        JSONArray r11 = new JSONArray();
    L25:
        if (r5 >= r9) goto L27;
        r11.put(r8.opt(r5));
        r5 = r5 + 1;
        goto L25
    L27:
        return r11;
    L13:
        r5 = 0;
        goto L16
    L5:
        r4 = null;
        goto L7
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.length <= 0) goto L20;
        Object r5 = r4[0];
        if ((r5 instanceof String) == true) goto L17;
        if ((r5 instanceof Number) == true) goto L17;
        if ((r5 instanceof JSONArray) == true) goto L15;
        return null;
    L15:
        return nf(r5, r4);
    L17:
        return qam(r5, r4);
    L20:
        return null;
    }

    private String qam(Object r6, Object[] r7) {
        if ((r6 instanceof String) == false) goto L6;
        String r8 = (String) r6;
    L9:
        Object r3 = null;
        if (r7.length < 2) goto L12;
        Object r4 = r7[1];
    L14:
        if (r7.length < 3) goto L16;
        r3 = r7[2];
    L16:
        int r9 = r8.length();
        if (r4 == null) goto L20;
        int r5 = qam(r4, 0);
        if (r5 < 0) goto L20;
        if (r5 <= r9) goto L23;
        r5 = r9;
    L23:
        if (r3 == null) goto L29;
        int r10 = qam(r3, 0);
        if (r10 < 0) goto L29;
        if (r10 > r9) goto L29;
        r9 = r10;
    L29:
        if (r5 <= r9) goto L32;
        r5 = r9;
    L32:
        return r8.substring(r5, r9);
    L20:
        r5 = 0;
        goto L23
    L12:
        r4 = null;
        goto L14
    L6:
        if ((r6 instanceof Number) == false) goto L8;
        r8 = r6.toString();
        goto L9
    L8:
        r8 = "";
        goto L9
    }

    private int qam(Object r3, int r4) {
        if ((r3 instanceof Number) == false) goto L7;
        return ((Number) r3).intValue();
    L7:
        if ((r3 instanceof String) == true) goto L13;
    L11:
        return r4;
    L13:
        return (int) Double.parseDouble((String) r3);
    }
}
