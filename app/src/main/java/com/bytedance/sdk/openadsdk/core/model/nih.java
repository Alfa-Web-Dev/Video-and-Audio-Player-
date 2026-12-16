package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nih {
    private List<String> nf;
    private String qam;

    public nih(String r5) {
        this.qam = "";
        this.nf = new ArrayList();
        if (TextUtils.isEmpty(r5) == false) goto L5;
        HashMap<String, Object> r6 = new HashMap();
    L16:
        this.qam = (String) r6.get("auto_test_param");     // Catch: Exception -> L11
        JSONArray r3 = new JSONArray((String) r6.get("auto_test_hosts"));     // Catch: Exception -> L11
        this.nf = new ArrayList();     // Catch: Exception -> L11
        int r7 = 0;
    L8:
        if (r7 >= r3.length()) goto L13;
        String r4 = r3.optString(r7);     // Catch: Exception -> L11
        this.nf.add(r4);     // Catch: Exception -> L11
        r7 = r7 + 1;
        goto L8
    L13:
        return;
    L11:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "evs5mje5etOtRdNYgA==", "B+cjnBfi", 45);
        com.bytedance.sdk.component.utils.vpf.lej("AutoTestModel", e.getMessage());
        return;
    L5:
        r6 = qam(r5);
        goto L16
    }

    public List<String> nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    private static final HashMap<String, Object> qam(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        HashMap<String, Object> r3 = new HashMap();
        JSONArray r4 = new JSONArray(r5);     // Catch: Exception -> L13
        int r6 = 0;
    L9:
        if (r6 >= r4.length()) goto L12;
        JSONObject r7 = r4.optJSONObject(r6);     // Catch: Exception -> L13
        r3.put(r7.optString("name"), r7.optString("value"));     // Catch: Exception -> L13
        r6 = r6 + 1;
        goto L9
    L12:
        return r3;
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "evs5mje5etOtRdNYgA==", "Uf0imzezRMaQ", 71);
        return new HashMap();
    L5:
        return new HashMap();
    }
}
