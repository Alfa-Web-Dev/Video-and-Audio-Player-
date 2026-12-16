package com.mbridge.msdk.foundation.controller;

import android.util.Log;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, com.mbridge.msdk.foundation.cache.d> f53461a;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.b$b, reason: collision with other inner class name */
    static class C0251b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static b f53462a;

        static {
            f53462a = new b(null);
        }
    }

    /* synthetic */ b(a r3) {
        this();
    }

    public static b a() {
        return C0251b.f53462a;
    }

    public com.mbridge.msdk.foundation.cache.d b(String r7, JSONArray r8) {
        if (this.f53461a != null) goto L6;
        this.f53461a = new HashMap();
    L6:
        if (this.f53461a.containsKey(r7) == true) goto L19;
        if (r8 != null) goto L17;
        JSONArray r3 = new JSONArray();     // Catch: Exception -> L13
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L11
        r9.put("c_cb", 0);     // Catch: Exception -> L11
        r9.put("t_disc", 0.95d);     // Catch: Exception -> L11
        r9.put("u_disc", 0.95d);     // Catch: Exception -> L11
        r9.put("max_ecppv_diff", 0);     // Catch: Exception -> L11
        r9.put("max_cache_num", 20);     // Catch: Exception -> L11
        r9.put("max_usage_limit", 10);     // Catch: Exception -> L11
        r9.put("time_interval", 7200);     // Catch: Exception -> L11
        r3.put(r9);     // Catch: Exception -> L11
    L10:
        r8 = r3;
    L11:
        Exception e3 = e;
    L15:
        Log.e("CandidateController", e3.getMessage());
    L13:
        e = move-exception;
        r3 = r8;
        e3 = e;
    L17:
        return a(r7, r8);
    L19:
        return this.f53461a.get(r7);
    }

    private b() {
        this.f53461a = new HashMap();
    }

    public com.mbridge.msdk.foundation.cache.d a(String r3, JSONArray r4) {
        if (this.f53461a != null) goto L6;
        this.f53461a = new HashMap();
    L6:
        if (this.f53461a.containsKey(r3) == true) goto L8;
        com.mbridge.msdk.foundation.cache.d r5 = new com.mbridge.msdk.foundation.cache.d(r3, r4);
        this.f53461a.put(r3, r5);
        return r5;
    L8:
        return this.f53461a.get(r3);
    }
}
