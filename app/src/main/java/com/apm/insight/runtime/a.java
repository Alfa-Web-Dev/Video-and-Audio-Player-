package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    static {
        new ConcurrentLinkedQueue();
    }

    public static boolean a(Object r3) {
        String r4 = com.apm.insight.entity.b.b(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return d.a(r4);
    }

    public static boolean b(Object r3) {
        String r4 = com.apm.insight.entity.b.b(r3);
        if (r4 == null) goto L9;
        d r5 = d.c(r4);
        if (r5 != null) goto L8;
        return false;
    L8:
        return r5.a();
    L9:
        return false;
    }

    public static boolean c() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "disable_looper_monitor"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "anr_with_traces_txt"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean f() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "upload_crash_crash"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean g() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "force_apm_crash"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean h() {
        if (a(new String[]{"custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace"}) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    private static JSONObject i() {
        return d.b(com.apm.insight.e.a().e());
    }

    public static boolean c(String r3) {
        if (d.a(r3) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return d.f(r3);
    }

    public static void a(JSONArray r6, boolean r7) {
        if (r6 == null) goto L25;
        com.apm.insight.a.a("apmconfig", "fromnet " + r7 + " : " + r6);
        if (r7 == false) goto L7;
        com.apm.insight.k.j.f();
    L7:
        int r3 = 0;
    L9:
        if (r3 >= r6.length()) goto L14;
        JSONObject r4 = r6.optJSONObject(r3);     // Catch: Throwable -> L18
        String r5 = r4.keys().next();     // Catch: Throwable -> L18
        JSONObject r8 = r4.optJSONObject(r5);     // Catch: Throwable -> L18
        com.apm.insight.a.a("update config " + r5 + " : " + r8);     // Catch: Throwable -> L18
        d.a(r5, r8);     // Catch: Throwable -> L18
        if (r7 == false) goto L13;
        com.apm.insight.k.j.a(r5);     // Catch: Throwable -> L18
    L13:
        r3 = r3 + 1;
        goto L9
    L14:
        k.a(a(r6, String.valueOf(com.apm.insight.e.a().e())));
        if (r7 == false) goto L24;
        com.apm.insight.k.j.a(r6);
        return;
    L24:
        return;
    }

    @Nullable
    public static JSONArray b() {
        String[] r3 = {"custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore"};
        JSONObject r4 = com.apm.insight.a.b(i(), r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        JSONArray r5 = r4.optJSONArray(r3[2]);
        com.apm.insight.a.a("ApmConfig", "normal get configArray: " + r3[2] + " : " + r5);
        return r5;
    }

    public static boolean b(String r3) {
        if (d.a(r3) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return d.g(r3);
    }

    @Nullable
    private static JSONObject a(JSONArray r3, String r4) {
        if (r3 != null) goto L5;
    L14:
        return null;
    L5:
        if (r3.length() == 0) goto L14;
        int r5 = 0;
    L9:
        if (r5 >= r3.length()) goto L14;
        JSONObject r6 = r3.optJSONObject(r5).optJSONObject(r4);
        if (r6 != null) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        return r6;
    }

    public static boolean a() {
        return l.e();
    }

    @Nullable
    public static String a(@Nullable JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        JSONObject r4 = r3.optJSONObject("exception_modules");
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.optString("npth");
    }

    public static int a(String... r3) {
        return com.apm.insight.a.a(i(), -1, r3);
    }

    public static int a(int r3, String... r4) {
        return com.apm.insight.a.a(i(), r3, r4);
    }

    public static boolean a(String r3) {
        if (d.a(r3) == true) goto L6;
        com.apm.insight.k.a.b();
    L6:
        return d.e(r3);
    }
}
