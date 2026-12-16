package com.bytedance.sdk.component.adexpress.dynamic.sh;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public String lej;
    public String nf;
    public List<qam> qam;
    public String sh;

    public static class qam {
        public JSONObject nf;
        public int qam;

        public qam() {
        }
    }

    public sh() {
    }

    public static sh qam(JSONObject r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        sh r3 = new sh();
        String r4 = r8.optString("custom_components");
        ArrayList r5 = new ArrayList();
        JSONArray r6 = new JSONArray(r4);     // Catch: JSONException -> L13
        int r7 = 0;
    L8:
        if (r7 >= r6.length()) goto L17;
        JSONObject r9 = r6.optJSONObject(r7);     // Catch: JSONException -> L13
        if (r9 == null) goto L15;
        qam r10 = new qam();     // Catch: JSONException -> L13
        r10.qam = r9.optInt("id");     // Catch: JSONException -> L13
        r10.nf = new JSONObject(r9.optString("componentLayout"));     // Catch: JSONException -> L13
        r5.add(r10);     // Catch: JSONException -> L13
    L15:
        r7 = r7 + 1;
    L17:
        r3.qam = r5;
        r3.nf = r8.optString("diff_data");
        r3.lej = r8.optString("style_diff");
        r3.sh = r8.optString("tag_diff");
        return r3;
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX60nX+sh", "f/cjlA61auOJTNFtgASnIVU=", "S+8/hgaYYMGGettIixiu", 40);
        goto L17
    }
}
