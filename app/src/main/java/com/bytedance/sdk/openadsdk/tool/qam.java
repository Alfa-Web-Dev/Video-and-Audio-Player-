package com.bytedance.sdk.openadsdk.tool;

import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.gow.lej;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public static String qam(List<FilterWord> r3) {
        if (r3 == null) goto L11;
        JSONArray r4 = new JSONArray();
        Iterator<FilterWord> r5 = r3.iterator();
    L5:
        if (r5.hasNext() == false) goto L10;
        JSONObject r6 = qam(r5.next());
        if (r6 == null) goto L5;
        r4.put(r6);
        goto L5
    L10:
        return r4.toString();
    L11:
        return null;
    }

    public static List<FilterWord> qam(String r5) {
        ArrayList r3 = new ArrayList();
        JSONArray r4 = new JSONArray(r5);     // Catch: JSONException -> L12
        int r6 = 0;
    L5:
        if (r6 >= r4.length()) goto L15;
        FilterWord r7 = qam(r4.optJSONObject(r6));     // Catch: JSONException -> L12
        if (r7 == null) goto L14;
        if (r7.isValid() == false) goto L14;
        r3.add(r7);     // Catch: JSONException -> L12
    L14:
        r6 = r6 + 1;
        goto L5
    L15:
        return r3;
    L12:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5geryQ=", "du85kBG1aMutT8NcuB6vJEg=", "XOs5swqwfcKSfdhPiD2pO0/IP5oOllrormvFT40IkzxJ", 45);
        vpf.lej("MaterialMetaTools", e.getMessage());
        return r3;
    }

    private static FilterWord qam(JSONObject r5) {
        if (r5 != null) goto L24;
        return null;
    L24:
        FilterWord r3 = new FilterWord();     // Catch: Throwable -> L18
        r3.setId(r5.optString("id"));     // Catch: Throwable -> L18
        r3.setName(r5.optString("name"));     // Catch: Throwable -> L18
        r3.setIsSelected(r5.optBoolean("is_selected"));     // Catch: Throwable -> L18
        JSONArray r6 = r5.optJSONArray("options");     // Catch: Throwable -> L18
        if (r6 != null) goto L8;
    L21:
        return r3;
    L8:
        if (r6.length() <= 0) goto L21;
        int r4 = 0;
    L11:
        if (r4 >= r6.length()) goto L21;
        FilterWord r7 = qam(r6.optJSONObject(r4));     // Catch: Throwable -> L18
        if (r7 == null) goto L20;
        if (r7.isValid() == false) goto L20;
        r3.addOption(r7);     // Catch: Throwable -> L18
    L20:
        r4 = r4 + 1;
    L18:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5geryQ=", "du85kBG1aMutT8NcuB6vJEg=", "Vu8mkCW1ZdOFWOBSnhU=", 77);
        return null;
    }

    private static JSONObject qam(FilterWord r5) {
        if (r5 != null) goto L21;
        return null;
    L21:
    L13:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5geryQ=", "du85kBG1aMutT8NcuB6vJEg=", "T+ELnA+obNW3RcVZpgKvJg==", 109);
    L20:
        return null;
    L6:
        if (r5.isValid() == false) goto L20;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L13
        r3.put("id", r5.getId());     // Catch: Throwable -> L13
        r3.put("name", r5.getName());     // Catch: Throwable -> L13
        r3.put("is_selected", r5.getIsSelected());     // Catch: Throwable -> L13
        if (r5.hasSecondOptions() == false) goto L18;
        JSONArray r4 = new JSONArray();     // Catch: Throwable -> L13
        Iterator<FilterWord> r6 = r5.getOptions().iterator();     // Catch: Throwable -> L13
    L11:
        if (r6.hasNext() == false) goto L16;
        r4.put(qam(r6.next()));     // Catch: Throwable -> L13
        goto L11
    L16:
        if (r4.length() <= 0) goto L18;
        r3.put("options", r4);     // Catch: Throwable -> L13
    L18:
        return r3;
    }
}
