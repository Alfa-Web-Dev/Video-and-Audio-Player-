package com.bytedance.sdk.component.qam;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class no {
    private nih qam;

    private no(nih r3) {
        this.qam = r3;
    }

    static no qam(nih r3) {
        return new no(r3);
    }

    <T> T qam(String r3, Type r4) throws JSONException {
        qam(r3);
        if (r4.equals(JSONObject.class) == true) goto L12;
        if ((r4 instanceof Class) == false) goto L10;
        if (JSONObject.class.isAssignableFrom((Class) r4) == true) goto L12;
    L10:
        return (T) this.qam.qam(r3, r4);
    L12:
        return (T) new JSONObject(r3);
    }

    <T> String qam(T r3) {
        if (r3 != null) goto L6;
        return "{}";
    L6:
        if ((r3 instanceof JSONObject) == false) goto L8;
    L11:
        String r4 = r3.toString();
    L12:
        qam(r4);
        return r4;
    L8:
        if ((r3 instanceof JSONArray) == true) goto L11;
        r4 = this.qam.qam(r3);
        goto L12
    }

    private static void qam(String r3) {
        if (r3.startsWith("{") == true) goto L5;
    L8:
        qgq.qam(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(r3)));
        return;
    L5:
        if (r3.endsWith("}") == false) goto L8;
    }
}
