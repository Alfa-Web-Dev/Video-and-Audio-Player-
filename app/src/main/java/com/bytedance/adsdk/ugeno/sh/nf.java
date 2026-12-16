package com.bytedance.adsdk.ugeno.sh;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.wc;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static String qam(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == true) goto L18;
        if (r4 == null) goto L18;
        if (r3.startsWith("${") == false) goto L18;
        if (r3.endsWith("}") == false) goto L18;
        qam r5 = wc.qam().lej();     // Catch: Throwable -> L19
        if (r5 == null) goto L18;
        qam.InterfaceC0047qam r6 = r5.qam(r3.substring(2, r3.length() - 1));     // Catch: Throwable -> L19
        if (r6 == null) goto L18;
        return (String) r6.qam(r4);
    L18:
        return r3;
    }

    public static Object qam(Object r3, JSONObject r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r5 = String.valueOf(r3);
        if (TextUtils.isEmpty(r5) == false) goto L9;
        return null;
    L9:
        if (r5.startsWith("${") == true) goto L11;
        return r3;
    L11:
        if (r5.endsWith("}") == true) goto L14;
        return r3;
    L14:
        return qam(r5, r4);
    }
}
