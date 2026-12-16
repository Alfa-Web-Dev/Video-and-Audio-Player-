package com.inmobi.media;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class wo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f49580a;

    public wo() {
        this.f49580a = new ConcurrentHashMap();
    }

    public final JSONObject a() {
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L7
        Iterator r4 = this.f49580a.entrySet().iterator();     // Catch: Exception -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Exception -> L7
        Df r6 = (Df) r5.getKey();     // Catch: Exception -> L7
        vo r7 = (vo) r5.getValue();     // Catch: Exception -> L7
        r3.put(String.valueOf(Ef.a(r6)), r7.a());     // Catch: Exception -> L7
        goto L4
    L9:
        return r3;
    L7:
        e = move-exception;
        Lazy r8 = P9.f47230a;
        P9.a(new L2(e));
        return new JSONObject();
    }
}
