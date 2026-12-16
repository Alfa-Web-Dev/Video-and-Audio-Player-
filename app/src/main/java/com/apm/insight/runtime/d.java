package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<String, d> f24277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f24278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f24279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24281e;

    static {
        f24277a = new HashMap();
    }

    private d(JSONObject r3, String r4) {
        this.f24278b = null;
        this.f24279c = null;
        this.f24280d = false;
        this.f24281e = r4;
        a(r3);
        f24277a.put(this.f24281e, this);
        com.apm.insight.a.a("after update aid ".concat(String.valueOf(r4)));
    }

    private void a(JSONObject r3) {
        this.f24278b = r3;
        if (r3 == null) goto L13;
        JSONObject r4 = r3.optJSONObject("error_module");
        if (r4 == null) goto L14;
        int r5 = r4.optInt("switcher");
        int r6 = r4.optInt("err_sampling_rate");
        boolean r7 = true;
        if (r5 != 1) goto L10;
        if (r6 != 1) goto L10;
    L11:
        this.f24280d = r7;
        return;
    L10:
        r7 = false;
        goto L11
    L14:
        return;
    }

    @Nullable
    public static JSONObject b(String r3) {
        d r4 = f24277a.get(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.f24278b;
    }

    public static d c(String r3) {
        return f24277a.get(r3);
    }

    public static long d(String r4) {
        d r5 = f24277a.get(r4);
        if (r5 == null) goto L10;
        return Long.decode(com.apm.insight.a.a(r5.f24278b, new String[]{"over_all", "get_settings_interval"})).longValue() * 1000;
    L11:
        return 3600000;
    L10:
        return 3600000;
    }

    public static boolean e(String r3) {
        d r4 = f24277a.get(r3);
        if (r4 == null) goto L9;
        JSONObject r5 = r4.f24278b;
        if (r5 == null) goto L9;
        if (1 != com.apm.insight.a.a(r5, 0, new String[]{"crash_module", "switcher"})) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean f(String r3) {
        d r4 = f24277a.get(r3);
        if (r4 == null) goto L9;
        JSONObject r5 = r4.f24278b;
        if (r5 == null) goto L9;
        if (1 != com.apm.insight.a.a(r5, 0, new String[]{"crash_module", "switcher"})) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean g(String r3) {
        d r4 = f24277a.get(r3);
        if (r4 == null) goto L9;
        JSONObject r5 = r4.f24278b;
        if (r5 == null) goto L9;
        if (1 != com.apm.insight.a.a(r5, 0, new String[]{"crash_module", "switcher"})) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean a() {
        if (this.f24278b != null) goto L7;
        return false;
    L7:
        return this.f24280d;
    }

    public static boolean a(String r3) {
        if (f24277a.get(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void a(String r3, JSONObject r4) {
        d r5 = f24277a.get(r3);
        if (r5 == null) goto L6;
        r5.a(r4);
        return;
    L6:
        new d(r4, r3);
    }
}
