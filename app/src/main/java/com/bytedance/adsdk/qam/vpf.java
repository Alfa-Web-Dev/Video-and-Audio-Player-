package com.bytedance.adsdk.qam;

import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vpf implements rmk {
    public vpf() {
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public Object qam(JSONObject r6, Object[] r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r7.length < 2) goto L39;
        String r3 = r7[0];
        Object r4 = r7[1];
        if (r7.length < 3) goto L10;
        Object r8 = r7[2];
    L12:
        if ((r4 instanceof String) == true) goto L14;
        return null;
    L14:
        String r5 = (String) r4;
        if (r3 != null) goto L18;
        return null;
    L18:
        if ((r3 instanceof String) == false) goto L21;
        String r9 = r3;
    L23:
        String[] r10 = r9.split(Pattern.quote(r5), -1);
        if (r8 != null) goto L27;
        return r10;
    L27:
        if ((r8 instanceof Number) == false) goto L37;
        int r11 = ((Number) r8).intValue();
        if (r11 >= 0) goto L31;
        return null;
    L31:
        if (r11 < r10.length) goto L34;
        return null;
    L34:
        return r10[r11];
    L37:
        return null;
    L21:
        if ((r3 instanceof Number) == false) goto L36;
        r9 = r3.toString();
        goto L23
    L36:
        return null;
    L10:
        r8 = null;
        goto L12
    L39:
        return null;
    }
}
