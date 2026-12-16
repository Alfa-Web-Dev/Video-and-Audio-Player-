package com.bytedance.sdk.component.qam;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class mug {
    private final Map<String, Object> qam;

    private mug() {
        this.qam = new ConcurrentHashMap();
    }

    public static mug qam() {
        return new mug();
    }

    public String nf() {
        JSONObject r3 = new JSONObject();
        Iterator<Map.Entry<String, Object>> r4 = this.qam.entrySet().iterator();     // Catch: JSONException -> L7
    L5:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, Object> r5 = r4.next();     // Catch: JSONException -> L7
        r3.put(r5.getKey(), r5.getValue());     // Catch: JSONException -> L7
        goto L5
    L9:
        return r3.toString();
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "ce87lFGWeuqTTQ==", "T+EHhgyyWtOSQ9la", 37);
        return "";
    }

    public mug qam(String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        if (r4 == null) goto L7;
        this.qam.put(r3, r4);
    L7:
        return this;
    }
}
