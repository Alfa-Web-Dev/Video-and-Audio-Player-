package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    public static String nf;
    public static final wc qam = null;
    public boolean jdl;
    public String lej;
    public boolean sh;
    public boolean wc;

    static {
        qam = new wc(null);
        nf = "";
    }

    public wc(String r5) {
        this.lej = "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js";
        this.sh = true;
        this.jdl = true;
        this.wc = true;
        JSONObject r6 = new JSONObject(r5).optJSONObject("performance_js");     // Catch: Exception -> L6
        String r3 = r6.optString("url", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js");     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.lej = r3;     // Catch: Exception -> L6
    L8:
        JSONArray r7 = r6.optJSONArray("execute_time");     // Catch: Exception -> L6
        ArrayList r4 = new ArrayList();     // Catch: Exception -> L6
        int r8 = 0;
    L10:
        if (r8 >= r7.length()) goto L12;
        r4.add(r7.optString(r8));     // Catch: Exception -> L6
        r8 = r8 + 1;     // Catch: Exception -> L6
        goto L10
    L12:
        this.sh = r4.contains("load_finish");     // Catch: Exception -> L6
        this.wc = r4.contains("load_fail");     // Catch: Exception -> L6
        this.jdl = r4.contains("load");     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "cf0Omg26YMCMY9lbgw==", "B+cjnBfi", 35);
    }
}
