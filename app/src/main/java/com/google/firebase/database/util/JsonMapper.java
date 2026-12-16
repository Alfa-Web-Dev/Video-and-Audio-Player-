package com.google.firebase.database.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
public class JsonMapper {
    public static Map a(String r3) {
        return h(new JSONObject(r3));
    L4:
        e = move-exception;
        throw new IOException(e);
    }

    public static Object b(String r3) {
        return f(new JSONTokener(r3).nextValue());
    L4:
        e = move-exception;
        throw new IOException(e);
    }

    public static String c(Map r3) {
        return d(r3);
    }

    public static String d(Object r3) {
        if (r3 != null) goto L6;
        return "null";
    L6:
        if ((r3 instanceof String) == false) goto L10;
        return JSONObject.quote((String) r3);
    L10:
        if ((r3 instanceof Number) == false) goto L17;
        return JSONObject.numberToString((Number) r3);
    L13:
        e = move-exception;
        throw new IOException("Could not serialize number", e);
    L17:
        if ((r3 instanceof Boolean) == true) goto L19;
        JSONStringer r4 = new JSONStringer();     // Catch: JSONException -> L26
        e(r3, r4);     // Catch: JSONException -> L26
        return r4.toString();
    L26:
        e = move-exception;
        throw new IOException("Failed to serialize JSON", e);
    L19:
        if (((Boolean) r3).booleanValue() == false) goto L22;
        return "true";
    L22:
        return "false";
    }

    private static void e(Object r3, JSONStringer r4) {
        if ((r3 instanceof Map) == false) goto L11;
        r4.object();
        Iterator r5 = ((Map) r3).entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        Map.Entry r6 = (Map.Entry) r5.next();
        r4.key((String) r6.getKey());
        e(r6.getValue(), r4);
        goto L6
    L8:
        r4.endObject();
        return;
    L11:
        if ((r3 instanceof Collection) == false) goto L18;
        r4.array();
        Iterator r7 = ((Collection) r3).iterator();
    L14:
        if (r7.hasNext() == false) goto L16;
        e(r7.next(), r4);
        goto L14
    L16:
        r4.endArray();
        return;
    L18:
        r4.value(r3);
    }

    private static Object f(Object r3) {
        if ((r3 instanceof JSONObject) == false) goto L7;
        return h((JSONObject) r3);
    L7:
        if ((r3 instanceof JSONArray) == false) goto L11;
        return g((JSONArray) r3);
    L11:
        if (r3.equals(JSONObject.NULL) == false) goto L14;
        return null;
    L14:
        return r3;
    }

    private static List g(JSONArray r3) {
        ArrayList r4 = new ArrayList(r3.length());
        int r5 = 0;
    L4:
        if (r5 >= r3.length()) goto L6;
        r4.add(f(r3.get(r5)));
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    private static Map h(JSONObject r4) {
        HashMap r3 = new HashMap(r4.length());
        Iterator<String> r5 = r4.keys();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = r5.next();
        r3.put(r6, f(r4.get(r6)));
        goto L4
    L6:
        return r3;
    }
}
