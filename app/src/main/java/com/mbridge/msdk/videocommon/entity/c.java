package com.mbridge.msdk.videocommon.entity;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58420b;

    public c(String r3, int r4) {
        this.f58419a = r3;
        this.f58420b = r4;
    }

    public int a() {
        return this.f58420b;
    }

    public void b(String r3) {
        this.f58419a = r3;
    }

    public String c() {
        return this.f58419a;
    }

    public String toString() {
        return "Reward{name='" + this.f58419a + "', amount=" + this.f58420b + '}';
    }

    public static c b() {
        return new c("Virtual Item", 1);
    }

    public void a(int r3) {
        this.f58420b = r3;
    }

    public static c a(String r3) {
        c r4 = null;
        com.mbridge.msdk.videocommon.setting.a r5 = com.mbridge.msdk.videocommon.setting.b.b().c();     // Catch: Exception -> L7
        if (TextUtils.isEmpty(r3) == false) goto L9;
        c r6 = b();     // Catch: Exception -> L7
    L6:
        r4 = r6;
    L13:
        if (r4 != null) goto L16;
        return b();
    L16:
        return r4;
    L9:
        if (r5 == null) goto L13;
        if (r5.g() == null) goto L13;
        r6 = r5.g().get(r3);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();
        return r4;
    }

    public static Map<String, c> a(JSONArray r6) {
        if (r6 != null) goto L4;
        return null;
    L4:
        if (r6.length() <= 0) goto L19;
        HashMap r3 = new HashMap();     // Catch: Exception -> L11
        int r4 = 0;
    L7:
        if (r4 >= r6.length()) goto L10;
        JSONObject r5 = r6.optJSONObject(r4);     // Catch: Exception -> L11
        String r7 = r5.optString("name");     // Catch: Exception -> L11
        int r8 = r5.optInt(RewardPlus.AMOUNT);     // Catch: Exception -> L11
        r3.put(r5.optString("id"), new c(r7, r8));     // Catch: Exception -> L11
        r4 = r4 + 1;
        goto L7
    L10:
        return r3;
    L11:
        e = move-exception;
        e.printStackTrace();
        return null;
    L19:
        return null;
    }

    public static c a(JSONObject r3) {
        if (r3 == null) goto L11;
        String r4 = r3.optString("name");     // Catch: Exception -> L5
        int r5 = r3.optInt(RewardPlus.AMOUNT);     // Catch: Exception -> L5
        r3.optString("id");     // Catch: Exception -> L5
        return new c(r4, r5);
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    L11:
        return null;
    }
}
