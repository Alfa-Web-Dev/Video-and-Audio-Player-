package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f58429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.videocommon.entity.c> f58430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f58431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f58432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f58433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f58434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f58435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f58437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f58438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f58439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f58440l;

    public a() {
        this.f58437i = 0;
        this.f58439k = "";
        this.f58440l = "";
    }

    public String a() {
        return this.f58438j;
    }

    public void b(String r3) {
        this.f58438j = r3;
    }

    public void c(String r3) {
        this.f58440l = r3;
    }

    public void d(String r3) {
        this.f58439k = r3;
    }

    public void e(long r3) {
        this.f58432d = r3;
    }

    public String f() {
        return this.f58440l;
    }

    public Map<String, com.mbridge.msdk.videocommon.entity.c> g() {
        return this.f58430b;
    }

    public long h() {
        return this.f58432d * 1000;
    }

    public long i() {
        return this.f58435g;
    }

    public String j() {
        return this.f58439k;
    }

    public JSONObject k() {
        JSONObject r3 = new JSONObject();
        Map<String, Integer> r4 = this.f58429a;     // Catch: Exception -> L16
        if (r4 != null) goto L6;
    L18:
        Map<String, com.mbridge.msdk.videocommon.entity.c> r5 = this.f58430b;     // Catch: Exception -> L16
        if (r5 != null) goto L21;
    L34:
        r3.put("getpf", this.f58431c);     // Catch: Exception -> L16
        r3.put("ruct", this.f58432d);     // Catch: Exception -> L16
        r3.put(CampaignEx.JSON_KEY_PLCT, this.f58433e);     // Catch: Exception -> L16
        r3.put("dlct", this.f58434f);     // Catch: Exception -> L16
        r3.put("vcct", this.f58435g);     // Catch: Exception -> L16
        r3.put("current_time", this.f58436h);     // Catch: Exception -> L16
        r3.put("vtag", this.f58439k);     // Catch: Exception -> L16
        r3.put("isDefault", this.f58437i);     // Catch: Exception -> L16
        return r3;
    L21:
        if (r5.size() <= 0) goto L34;
        JSONArray r6 = new JSONArray();     // Catch: Exception -> L28
        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.entity.c>> r7 = this.f58430b.entrySet().iterator();     // Catch: Exception -> L28
    L24:
        if (r7.hasNext() == false) goto L31;
        Map.Entry<String, com.mbridge.msdk.videocommon.entity.c> r8 = r7.next();     // Catch: Exception -> L28
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L28
        String r10 = r8.getKey();     // Catch: Exception -> L28
        com.mbridge.msdk.videocommon.entity.c r11 = r8.getValue();     // Catch: Exception -> L28
        if (r11 == null) goto L30;
        r9.put("name", r11.c());     // Catch: Exception -> L28
        r9.put(RewardPlus.AMOUNT, r11.a());     // Catch: Exception -> L28
        r9.put("id", r10);     // Catch: Exception -> L28
    L30:
        r6.put(r9);     // Catch: Exception -> L28
        goto L24
    L31:
        r3.put("reward", r6);     // Catch: Exception -> L28
    L28:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L16
        goto L34
    L6:
        if (r4.size() <= 0) goto L18;
        JSONObject r12 = new JSONObject();     // Catch: Exception -> L11
        Iterator<Map.Entry<String, Integer>> r13 = this.f58429a.entrySet().iterator();     // Catch: Exception -> L11
    L9:
        if (r13.hasNext() == false) goto L13;
        Map.Entry<String, Integer> r14 = r13.next();     // Catch: Exception -> L11
        r12.put(r14.getKey(), r14.getValue().intValue());     // Catch: Exception -> L11
        goto L9
    L13:
        r3.put("caplist", r12);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    public void a(long r3) {
        this.f58436h = r3;
    }

    public void b(long r3) {
        this.f58434f = r3;
    }

    public void c(long r3) {
        this.f58431c = r3;
    }

    public long d() {
        return this.f58431c * 1000;
    }

    public long e() {
        return this.f58433e * 1000;
    }

    public void f(long r3) {
        this.f58435g = r3;
    }

    public void a(Map<String, Integer> r3) {
        this.f58429a = r3;
    }

    public long b() {
        return this.f58436h;
    }

    public long c() {
        return this.f58434f;
    }

    public void d(long r3) {
        this.f58433e = r3;
    }

    public void a(int r3) {
        this.f58437i = r3;
    }

    public void b(Map<String, com.mbridge.msdk.videocommon.entity.c> r3) {
        this.f58430b = r3;
    }

    public static a a(String r9) {
        a r3 = null;
        if (TextUtils.isEmpty(r9) == false) goto L29;
    L28:
        return r3;
    L29:
        a r4 = new a();     // Catch: Exception -> L26
        JSONObject r5 = new JSONObject(r9);     // Catch: Exception -> L19
        JSONObject r10 = r5.optJSONObject("caplist");     // Catch: Exception -> L19
        r4.b(r5.optString("ab_id", ""));     // Catch: Exception -> L19
        r4.c(r5.optString("rid", ""));     // Catch: Exception -> L19
        if (r10 != null) goto L8;
    L23:
        r4.b(com.mbridge.msdk.videocommon.entity.c.a(r5.optJSONArray("reward")));     // Catch: Exception -> L19
        r4.c(r5.optLong("getpf", 43200));     // Catch: Exception -> L19
        r4.e(r5.optLong("ruct", 5400));     // Catch: Exception -> L19
        r4.d(r5.optLong(CampaignEx.JSON_KEY_PLCT, 3600));     // Catch: Exception -> L19
        r4.b(r5.optLong("dlct", 3600));     // Catch: Exception -> L19
        r4.f(r5.optLong("vcct", 5));     // Catch: Exception -> L19
        r4.a(r5.optLong("current_time"));     // Catch: Exception -> L19
        r4.d(r5.optString("vtag", ""));     // Catch: Exception -> L19
        return r4;
    L8:
        if (r10.length() <= 0) goto L23;
        HashMap r6 = new HashMap();     // Catch: Exception -> L19
        Iterator<String> r7 = r10.keys();     // Catch: Exception -> L19
    L10:
        if (r7 == null) goto L22;
        if (r7.hasNext() == false) goto L22;
        String r8 = r7.next();     // Catch: Exception -> L19
        int r11 = r10.optInt(r8, 1000);     // Catch: Exception -> L19
        if (TextUtils.isEmpty(r8) == true) goto L10;
        if (TextUtils.isEmpty(r8) == true) goto L21;
        if (r11 != 0) goto L21;
        r6.put(r8, 1000);     // Catch: Exception -> L19
    L21:
        r6.put(r8, Integer.valueOf(r11));     // Catch: Exception -> L19
    L22:
        r4.a(r6);     // Catch: Exception -> L19
    L19:
        e = e;
        r3 = r4;
    L27:
        e.printStackTrace();
    L26:
        e = e;
        goto L27
    }
}
