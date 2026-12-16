package com.bytedance.adsdk.qam;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qz implements rmk {
    public qz() {
    }

    public Integer nf(JSONObject r3, Object[] r4) {
        if (r4 != null) goto L5;
    L41:
        return 0;
    L5:
        if (r4.length == 0) goto L41;
        Object r5 = r4[0];
        if (r5 == null) goto L41;
        if ((r5 instanceof String) == false) goto L14;
        return Integer.valueOf(((String) r5).length());
    L14:
        if ((r5 instanceof Set) == false) goto L18;
        return Integer.valueOf(((Set) r5).size());
    L18:
        if ((r5 instanceof List) == false) goto L22;
        return Integer.valueOf(((List) r5).size());
    L22:
        if ((r5 instanceof Map) == false) goto L26;
        return Integer.valueOf(((Map) r5).size());
    L26:
        if (r5.getClass().isArray() == false) goto L30;
        return Integer.valueOf(Array.getLength(r5));
    L30:
        if ((r5 instanceof Number) == false) goto L34;
        return Integer.valueOf(r5.toString().length());
    L34:
        if ((r5 instanceof JSONObject) == false) goto L38;
        return Integer.valueOf(((JSONObject) r5).length());
    L38:
        if ((r5 instanceof JSONArray) == false) goto L41;
        return Integer.valueOf(((JSONArray) r5).length());
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }
}
