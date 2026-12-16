package com.bytedance.sdk.openadsdk.sh.qam.qam;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dvi extends nih<JSONObject> {
    private static final AtomicInteger qam = null;

    static {
        qam = new AtomicInteger(0);
    }

    public dvi(String r3, JSONObject r4) {
        super(r3, r4);
    }

    public static JSONObject qam(JSONObject r5) {
        JSONObject r3 = new JSONObject();
        if (r5 != null) goto L16;
    L14:
        return r3;
    L16:
        Iterator<String> r4 = r5.keys();     // Catch: Exception -> L15
    L7:
        if (r4.hasNext() == false) goto L9;
        String r6 = r4.next();     // Catch: Exception -> L15
        r3.putOpt(r6, r5.opt(r6));     // Catch: Exception -> L15
        goto L7
    L9:
        String r7 = r3.optString("event_extra");     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r7) == false) goto L12;
        JSONObject r8 = new JSONObject();     // Catch: Exception -> L15
    L13:
        r8.putOpt("_nl", 1);     // Catch: Exception -> L15
        r8.putOpt("_ei", Integer.valueOf(qam.getAndAdd(1)));     // Catch: Exception -> L15
        r8.putOpt("_reqc", 0);     // Catch: Exception -> L15
        r3.putOpt("event_extra", r8.toString());     // Catch: Exception -> L15
        goto L14
    L12:
        r8 = new JSONObject(r7);     // Catch: Exception -> L15
        goto L13
    }

    @Override // com.bytedance.qam.qam
    public byte[] sh() {
        JSONObject r3 = lej();
        if (r3 == null) goto L8;
        String r4 = r3.toString();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getBytes(StandardCharsets.UTF_8);
    L8:
        return null;
    }
}
