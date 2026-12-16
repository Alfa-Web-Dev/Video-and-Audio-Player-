package com.mbridge.msdk.setting;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.y0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f55754a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile h f55755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile g f55756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashMap<String, l> f55757d;

    static {
        f55757d = new HashMap();
    }

    private h() {
    }

    public static void a(Context r5, String r6) {
        Map<String, Object> r3 = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e() == true) goto L33;
    L6:
        FastKV r4 = null;
    L8:
        if (r4 == null) goto L35;
        r3 = r4.getAll();     // Catch: Exception -> L31
    L10:
        if (r3 == null) goto L51;
        Iterator<String> r7 = r3.keySet().iterator();     // Catch: Exception -> L18
    L13:
        if (r7.hasNext() == false) goto L54;
        String r8 = r7.next();     // Catch: Exception -> L18
        if (r8.startsWith(r6 + "_") == false) goto L13;
        f55757d.put(r8, l.l((String) r3.get(r8)));     // Catch: Exception -> L18
        goto L13
    L54:
        return;
    L18:
        e = move-exception;
        e.printStackTrace();
        return;
    L51:
        return;
    L35:
        Map<String, ?> r9 = r5.getSharedPreferences("mbridge", 0).getAll();     // Catch: Exception -> L28
        Iterator<String> r10 = r9.keySet().iterator();     // Catch: Exception -> L28
    L23:
        if (r10.hasNext() == false) goto L53;
        String r11 = r10.next();     // Catch: Exception -> L28
        if (r11.startsWith(r6 + "_") == false) goto L23;
        f55757d.put(r11, l.l((String) r9.get(r11)));     // Catch: Exception -> L28
        goto L23
    L53:
        return;
    L28:
        e = move-exception;
        e.printStackTrace();
        return;
    L33:
        r4 = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.f53819l), "mbridge").build();     // Catch: Exception -> L32
        goto L8
    }

    public static h b() {
        if (f55755b != null) goto L16;
        monitor-enter(h.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f55755b != null) goto L11;
        f55755b = new h();     // Catch: Throwable -> L9
    L11:
        monitor-exit(h.class);     // Catch: Throwable -> L9
    L16:
        return f55755b;
    }

    public g c() {
        if (f55756c == null) goto L7;
        return f55756c;
    L7:
        return a();
    }

    public g d(String r4) {
        if (f55756c != null) goto L20;
        String r5 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r4);     // Catch: Exception -> L9
        if (TextUtils.isEmpty(r5) == true) goto L20;
        JSONObject r3 = new JSONObject(r5);     // Catch: Exception -> L9
        if (r3.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B) == false) goto L12;
        r3.remove(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);     // Catch: Exception -> L9
    L12:
        if (r3.has("c") == false) goto L14;
        r3.remove("c");     // Catch: Exception -> L9
    L14:
        f55756c = g.D(r3.toString());     // Catch: Exception -> L9
        if (f55756c == null) goto L20;
        f55756c.O0();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
    L20:
        return f55756c;
    }

    public l e(String r3, String r4) {
        l r5 = b(r3, r4);
        if (r5 != null) goto L5;
    L7:
        return r5;
    L5:
        if (r5.L() != 0) goto L7;
        r5.d(1);
        goto L7
    }

    public String f(String r3, String r4) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r3 + "_" + r4);
    }

    public boolean g(String r6, String r7) {
        g r3 = d(r7);
        if (g(r7) == true) goto L5;
    L7:
        l r8 = e(r7, r6);
        if (r3 == null) goto L14;
        if (r8 == null) goto L14;
        long r4 = r3.u0() * 1000;
        long r5 = System.currentTimeMillis();
        long r9 = r8.o() + r4;
        if (r9 <= r5) goto L14;
        q0.c(f55754a, "unit setting  nexttime is not ready  [settingNextRequestTime= " + r9 + " currentTime = " + r5 + "]");
        return false;
    L14:
        q0.c(f55754a, "unit setting timeout or not exists");
        return true;
    L5:
        if (a(r7, 1, r6) == false) goto L7;
        new j().b(com.mbridge.msdk.foundation.controller.c.n().d(), r7, com.mbridge.msdk.foundation.controller.c.n().c());
        goto L7
    }

    public void h(String r4) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().c("ivreward_" + r4);
    }

    public void i(String r4, String r5) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("ivreward_" + r4, r5);
    }

    public void j(String r5, String r6) {
        String r3 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r5 + "_" + r6);     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r3) == true) goto L8;
        JSONObject r4 = new JSONObject(r3);     // Catch: Throwable -> L6
        r4.put("current_time", System.currentTimeMillis());     // Catch: Throwable -> L6
        a(r5, r6, r4.toString());     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        q0.b(f55754a, th.getMessage());
    }

    public void h(String r3, String r4) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r3, r4);
        f55756c = g.D(r4);
        if (f55756c == null) goto L5;
        f55756c.O0();
        com.mbridge.msdk.config.manager.a.c().a(r3, r4);
    L5:
        i.a(f55756c);
        g0.a().a(f55756c.R());
    }

    public void i(String r5) {
        String r3 = e(r5);     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r3) == true) goto L8;
        JSONObject r4 = new JSONObject(r3);     // Catch: Throwable -> L6
        r4.put("current_time", System.currentTimeMillis());     // Catch: Throwable -> L6
        h(r5, r4.toString());     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        q0.b(f55754a, th.getMessage());
    }

    public String f(String r4) {
        g r5 = d(r4);
        if (r5 != null) goto L5;
        return "0";
    L5:
        int r3 = r5.e0();
        String r6 = r5.d0();
        if (TextUtils.isEmpty(r6) == false) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r3 == 0) goto L15;
        if (r7 == false) goto L15;
        return "1";
    L15:
        return "0";
    L8:
        if (r6.equalsIgnoreCase("null") == true) goto L10;
        r7 = true;
        goto L11
    }

    public String c(String r4) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("ivreward_" + r4);
    }

    public String e(String r3) {
        if (r3 != null) goto L14;
        return "";
    L14:
        String r4 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r3);     // Catch: Exception -> L9
        if (r4 != null) goto L8;
        return "";
    L8:
        return r4;
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        e.printStackTrace();
    L13:
        return "";
    }

    public l c(String r3, String r4) {
        l r5 = a(r3, r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return l.N();
    }

    public g b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        g r4 = d(r3);     // Catch: Exception -> L10
        if (r4 == null) goto L9;
        return r4;
    L9:
        return a();
    L5:
        return a();
    L11:
        return a();
    }

    public boolean g(String r7) {
        g r8 = d(r7);
        if (r8 == null) goto L8;
        long r3 = r8.B() * 1000;
        long r4 = System.currentTimeMillis();
        long r5 = r8.x() + r3;
        if (r5 <= r4) goto L8;
        q0.c(f55754a, "app setting nexttime is not ready  [settingNextRequestTime= " + r5 + " currentTime = " + r4 + "]");
        return false;
    L8:
        q0.c(f55754a, "app setting timeout or not exists");
        return true;
    }

    private l b(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        r3 = com.mbridge.msdk.foundation.controller.c.n().b();
    L5:
        String r5 = r3 + "_" + r4;
        if (f55757d.containsKey(r5) == true) goto L8;
        l r6 = null;
        r6 = l.l(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r5));     // Catch: Exception -> L12
        f55757d.put(r5, r6);     // Catch: Exception -> L12
        return r6;
    L12:
        e = move-exception;
        e.printStackTrace();
        return r6;
    L8:
        return f55757d.get(r5);
    }

    public l d(String r3, String r4) {
        l r5 = e(r3, r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return l.N();
    }

    public void a(String r3) {
        i.a(r3, this);
    }

    public g a() {
        return i.a();
    }

    public l a(String r3, String r4) {
        return b(r3, r4);
    }

    public boolean a(String r12, int r13, String r14) {
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L6
        String r15 = r12 + "_" + r13 + "_" + r14;     // Catch: Exception -> L6
        long r4 = System.currentTimeMillis();     // Catch: Exception -> L6
        long r5 = 0;
        long r7 = ((Long) y0.a(r3, r15, 0L)).longValue();     // Catch: Exception -> L6
        g r16 = d(r12);     // Catch: Exception -> L6
        if (r16 != null) goto L8;
        r16 = b().a();     // Catch: Exception -> L6
    L10:
        if ((r5 + (r16.p0() * 1000)) <= r4) goto L12;
        return false;
    L12:
        y0.b(r3, r15, Long.valueOf(r4));     // Catch: Exception -> L6
        return true;
    L8:
        r5 = r7;
    L6:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public JSONObject a(JSONObject r8, JSONObject r9) {
        if (r8 != null) goto L5;
    L26:
        return r9;
    L5:
        if (r8.length() == 0) goto L26;
        if (r9 != null) goto L9;
    L25:
        return r8;
    L9:
        if (r9.length() == 0) goto L25;
        Iterator<String> r3 = r9.keys();
    L13:
        if (r3.hasNext() == false) goto L25;
        String r4 = r3.next();
        if ("unitSetting".equals(r4) == false) goto L22;
        if (r8.has("unitSetting") == false) goto L22;
        JSONArray r5 = r8.getJSONArray("unitSetting");     // Catch: Exception -> L20
        r5.put(0, a((JSONObject) r5.get(0), (JSONObject) r9.getJSONArray("unitSetting").get(0)));     // Catch: Exception -> L20
        r8.put(r4, r5);     // Catch: Exception -> L20
    L22:
        r8.put(r4, r9.opt(r4));     // Catch: Exception -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public void a(String r3, String r4, String r5) {
        String r6 = r3 + "_" + r4;
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(r6, r5);
        f55757d.put(r6, l.l(r5));
    }
}
