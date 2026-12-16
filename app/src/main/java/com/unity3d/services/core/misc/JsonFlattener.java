package com.unity3d.services.core.misc;

import com.unity3d.services.core.log.DeviceLog;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class JsonFlattener {
    private final JSONObject _jsonData;

    public JsonFlattener(JSONObject r3) {
        this._jsonData = r3;
    }

    private boolean shouldIncludeKey(String r3, List<String> r4, List<String> r5) {
        if (r5.contains(r3) == false) goto L6;
        return false;
    L6:
        if (r4.size() > 0) goto L9;
        return false;
    L9:
        return r4.contains(r3);
    }

    public JSONObject flattenJson(String r3, JsonFlattenerRules r4) {
        if (r4 != null) goto L6;
        return new JSONObject();
    L6:
        return flattenJson(r3, r4.getTopLevelToInclude(), r4.getReduceKeys(), r4.getSkipKeys());
    }

    public JSONObject flattenJson(String r8, List<String> r9, List<String> r10, List<String> r11) {
        JSONObject r3 = new JSONObject();
        Iterator<String> r6 = this._jsonData.keys();     // Catch: JSONException -> L12
    L4:
        if (r6.hasNext() == false) goto L16;
        String r4 = r6.next();     // Catch: JSONException -> L12
        if (shouldIncludeKey(r4, r9, r11) == false) goto L4;
        Object r5 = this._jsonData.opt(r4);     // Catch: JSONException -> L12
        if ((r5 instanceof JSONObject) == false) goto L14;
        JsonFlattener r7 = new JsonFlattener((JSONObject) r5);     // Catch: JSONException -> L12
        String r12 = r8;
        List<String> r13 = r10;
        List<String> r14 = r11;
        r7.flattenJson(r12, r4, r3, r13, r14);     // Catch: JSONException -> L12
        r8 = r12;
    L15:
        r10 = r13;
        r11 = r14;
        goto L4
    L14:
        r13 = r10;
        r14 = r11;
        r3.put(r4, r5);     // Catch: JSONException -> L12
        goto L15
    L16:
        return r3;
    L12:
        e = move-exception;
        DeviceLog.error("Could not flatten JSON: %s", new Object[]{e.getMessage()});
        return r3;
    }

    public void flattenJson(String r10, String r11, JSONObject r12, List<String> r13, List<String> r14) throws JSONException {
        Iterator<String> r3 = this._jsonData.keys();
    L4:
        if (r3.hasNext() == false) goto L17;
        String r4 = r3.next();
        if (r14.contains(r4) == true) goto L4;
        Object r5 = this._jsonData.get(r4);
        if (r13.contains(r4) == false) goto L11;
        String r6 = r11;
    L13:
        if ((r5 instanceof JSONObject) == false) goto L15;
        String r7 = r10;
        JSONObject r8 = r12;
        List<String> r9 = r13;
        List<String> r15 = r14;
        new JsonFlattener((JSONObject) r5).flattenJson(r7, r6, r8, r9, r15);
    L16:
        r10 = r7;
        r12 = r8;
        r13 = r9;
        r14 = r15;
        goto L4
    L15:
        r7 = r10;
        r8 = r12;
        r9 = r13;
        r15 = r14;
        r8.put(r6, r5);
        goto L16
    L11:
        r6 = String.format("%s%s%s", new Object[]{r11, r10, r4});
        goto L13
    }
}
