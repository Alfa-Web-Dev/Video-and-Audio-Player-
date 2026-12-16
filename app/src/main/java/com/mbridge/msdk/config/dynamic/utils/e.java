package com.mbridge.msdk.config.dynamic.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public e() {
    }

    public Map<String, Object> a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return a(new JSONObject(r3));
    L8:
        e = move-exception;
        q0.b("JSONParser", e.getMessage(), e);
        return new HashMap();
    L5:
        return new HashMap();
    }

    public Map<String, Object> a(JSONObject r6) {
        LinkedHashMap r3 = new LinkedHashMap();
        if (r6 != null) goto L5;
    L21:
        return r3;
    L5:
        if (r6.length() == 0) goto L21;
        Iterator<String> r4 = r6.keys();     // Catch: Throwable -> L13
    L8:
        if (r4.hasNext() == false) goto L21;
        String r5 = r4.next();     // Catch: Throwable -> L13
        Object r7 = r6.get(r5);     // Catch: Throwable -> L13
        if ((r7 instanceof JSONObject) == true) goto L12;
        if ((r7 instanceof JSONArray) == true) goto L17;
        r3.put(r5, r7);     // Catch: Throwable -> L13
        goto L8
    L17:
        r3.put(r5, a((JSONArray) r7));     // Catch: Throwable -> L13
        goto L8
    L12:
        r3.put(r5, a((JSONObject) r7));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        q0.b("JSONParser", th.getMessage(), th);
        goto L21
    }

    public List<Object> a(JSONArray r5) {
        ArrayList r3 = new ArrayList(r5.length());
        int r4 = 0;
    L18:
        if (r4 >= r5.length()) goto L15;
        Object r6 = r5.get(r4);     // Catch: Throwable -> L8
        if ((r6 instanceof JSONObject) == false) goto L11;
        r3.add(a((JSONObject) r6));     // Catch: Throwable -> L8
    L14:
        r4 = r4 + 1;
        goto L18
    L11:
        if ((r6 instanceof JSONArray) == false) goto L13;
        r3.add(a((JSONArray) r6));     // Catch: Throwable -> L8
        goto L14
    L13:
        r3.add(r6);     // Catch: Throwable -> L8
        goto L14
    L15:
        return r3;
    L8:
        th = move-exception;
        q0.b("JSONParser", th.getMessage(), th);
        return r3;
    }
}
