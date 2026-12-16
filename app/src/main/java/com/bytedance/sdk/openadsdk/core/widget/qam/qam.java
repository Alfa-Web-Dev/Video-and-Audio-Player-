package com.bytedance.sdk.openadsdk.core.widget.qam;

import android.util.Log;
import android.webkit.CookieManager;
import com.tiktok.util.UrlConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public static Map<String, String> qam(Map<String, List<String>> r5, String r6) {
        HashMap r3 = new HashMap();
        if (r5 != null) goto L5;
    L22:
        return r3;
    L5:
        if (r5.isEmpty() == true) goto L22;
        ArrayList r4 = new ArrayList();
        Iterator<Map.Entry<String, List<String>>> r7 = r5.entrySet().iterator();
    L9:
        if (r7.hasNext() == false) goto L20;
        Map.Entry<String, List<String>> r8 = r7.next();
        String r9 = r8.getKey();
        List<String> r10 = r8.getValue();
        if (r9 == null) goto L9;
        if (r10 == null) goto L9;
        if (r10.isEmpty() == true) goto L9;
        if (r9.equalsIgnoreCase("set-cookie") == true) goto L17;
        r3.put(r9, qam(r10));
        goto L9
    L17:
        r4.addAll(r10);
        goto L9
    L20:
        if (r4.isEmpty() == true) goto L22;
        qam(r4, r6);
        goto L22
    }

    private static String qam(List<String> r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.isEmpty() == true) goto L23;
        int r4 = 0;
        if (r3.size() == 1) goto L9;
        StringBuilder r5 = new StringBuilder();
    L12:
        if (r4 >= r3.size()) goto L17;
        if (r4 <= 0) goto L15;
        r5.append(", ");
    L15:
        r5.append(r3.get(r4));
        r4 = r4 + 1;
        goto L12
    L17:
        return r5.toString();
    L9:
        return r3.get(0);
    L23:
        return "";
    }

    private static void qam(List<String> r7, String r8) {
        CookieManager r3 = CookieManager.getInstance();
        Iterator<String> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L10;
        String r4 = r9.next();
        r3.setCookie(UrlConst.HTTPS.concat(String.valueOf(r8)), r4);     // Catch: Exception -> L8
        r3.flush();     // Catch: Exception -> L8
        Log.d("Cookie", "Set cookie for " + r8 + ": " + r4);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "c+sskQauSsiOXNJPmBSy", "U+8jkQ+5WsKUadhShxilOw==", 83);
        Log.e("Cookie", "Failed to set cookie", e);
        goto L4
    }
}
