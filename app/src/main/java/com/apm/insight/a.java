package com.apm.insight;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import com.facebook.internal.FacebookRequestErrorClassification;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f23799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f23800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f23801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ICrashFilter f23802d;

    public a() {
        this.f23799a = new HashMap();
        this.f23800b = new HashMap();
        this.f23801c = new HashMap();
        this.f23802d = null;
    }

    private void c(CrashType r3, AttachUserData r4) {
        if (this.f23799a.get(r3) != null) goto L5;
        List<AttachUserData> r5 = new ArrayList();
        this.f23799a.put(r3, r5);
    L6:
        r5.add(r4);
        return;
    L5:
        r5 = this.f23799a.get(r3);
        goto L6
    }

    private void d(CrashType r3, AttachUserData r4) {
        if (this.f23800b.get(r3) != null) goto L5;
        List<AttachUserData> r5 = new ArrayList();
        this.f23800b.put(r3, r5);
    L6:
        r5.add(r4);
        return;
    L5:
        r5 = this.f23800b.get(r3);
        goto L6
    }

    private void e(CrashType r3, AttachUserData r4) {
        List<AttachUserData> r5 = this.f23799a.get(r3);
        if (r5 == null) goto L6;
        r5.remove(r4);
        return;
    }

    private void f(CrashType r3, AttachUserData r4) {
        List<AttachUserData> r5 = this.f23800b.get(r3);
        if (r5 == null) goto L6;
        r5.remove(r4);
        return;
    }

    @NonNull
    private static File g() {
        File r3 = new File(j.e(e.g()), "maps.txt");
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        r3.getParentFile().mkdirs();
        r3.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.f(r3.getAbsolutePath());
        return r3;
    }

    @NonNull
    private static File h() {
        File r3 = new File(j.e(e.g()), "meminfo.txt");
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        r3.getParentFile().mkdirs();
        r3.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.d(r3.getAbsolutePath());
        return r3;
    }

    private static File i() {
        File r3 = new File(j.e(e.g()), "fds.txt");
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        r3.getParentFile().mkdirs();
        r3.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.e(r3.getAbsolutePath());
        return r3;
    }

    private static File j() {
        File r3 = new File(j.e(e.g()), "threads.txt");
        if (r3.exists() == false) goto L5;
        return r3;
    L5:
        r3.getParentFile().mkdirs();
        r3.createNewFile();     // Catch: IOException -> L9
    L7:
        NativeImpl.g(r3.getAbsolutePath());
        return r3;
    }

    final void a(AttachUserData r3, CrashType r4) {
        if (r4 != CrashType.ALL) goto L6;
        c(CrashType.LAUNCH, r3);
        c(CrashType.JAVA, r3);
        c(CrashType.CUSTOM_JAVA, r3);
        c(CrashType.NATIVE, r3);
        c(CrashType.ANR, r3);
        c(CrashType.DART, r3);
        return;
    L6:
        c(r4, r3);
    }

    final void b(AttachUserData r3, CrashType r4) {
        if (r4 != CrashType.ALL) goto L6;
        d(CrashType.LAUNCH, r3);
        d(CrashType.JAVA, r3);
        d(CrashType.CUSTOM_JAVA, r3);
        d(CrashType.NATIVE, r3);
        d(CrashType.ANR, r3);
        d(CrashType.DART, r3);
        return;
    L6:
        d(r4, r3);
    }

    public static File e() {
        File r3 = new File(j.e(e.g()), "anr_trace.txt");
        if (r3.exists() == false) goto L6;
    L10:
        return r3;
    L6:
        if (com.apm.insight.runtime.a.e() == false) goto L10;
        File r4 = new File("/data/anr/traces.txt");
        if (r4.exists() == false) goto L10;
        BufferedReader r5 = null;
        r3.getParentFile().mkdirs();     // Catch: Throwable -> L30 IOException -> L34
        BufferedReader r6 = new BufferedReader(new FileReader(r4));     // Catch: Throwable -> L30 IOException -> L34
    L41:
        BufferedWriter r7 = new BufferedWriter(new FileWriter(r3));     // Catch: Throwable -> L27 IOException -> L29
        int r8 = 0;
    L37:
        String r9 = r6.readLine();     // Catch: Throwable -> L21 IOException -> L36
        if (r9 == null) goto L23;
        r7.write(r9);     // Catch: Throwable -> L21 IOException -> L36
        r7.write(10);     // Catch: Throwable -> L21 IOException -> L36
        r8 = r8 + r9.length();
        if (r8 < 1048576) goto L37;
    L23:
        a(r6);
    L24:
        a(r7);
        return r3;
    L21:
        th = th;
    L22:
        r5 = r6;
    L32:
        a(r5);
        a(r7);
        throw th;
    L26:
        r5 = r6;
    L35:
        a(r5);
        goto L24
    L29:
        r7 = null;
    L27:
        th = th;
        r7 = null;
    L34:
        r7 = null;
    L30:
        th = th;
        r7 = null;
        goto L32
    }

    public static int f() {
        return new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
    L5:
        return -1;
    }

    public static void c() {
        File r3 = new File(e.g().getFilesDir(), "apminsight/crashCommand");
        if (r3.exists() == false) goto L17;
        File[] r4 = r3.listFiles();
        if (r4 == null) goto L26;
        int r5 = r4.length;
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L27;
        File r7 = r4[r6];
        r7.getName().split("_")[0].equals("0");     // Catch: Throwable -> L13
        r7.delete();     // Catch: Throwable -> L13
    L16:
        r6 = r6 + 1;
    L13:
        th = move-exception;
        c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        r7.delete();     // Catch: Throwable -> L18
        goto L16
    L27:
        return;
    L26:
        return;
    }

    public static void d() {
        int r3 = e.i().getLogcatDumpCount();     // Catch: Throwable -> L6
        int r4 = e.i().getLogcatLevel();     // Catch: Throwable -> L6
        a(e.f(), r3, r4);     // Catch: Throwable -> L6
        if (e.v() == false) goto L9;
        g();     // Catch: Throwable -> L6
        i();     // Catch: Throwable -> L6
        h();     // Catch: Throwable -> L6
        j();     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    final void a(CrashType r3, AttachUserData r4) {
        if (r3 != CrashType.ALL) goto L6;
        e(CrashType.LAUNCH, r4);
        e(CrashType.JAVA, r4);
        e(CrashType.CUSTOM_JAVA, r4);
        e(CrashType.NATIVE, r4);
        e(CrashType.ANR, r4);
        e(CrashType.DART, r4);
        return;
    L6:
        e(r3, r4);
    }

    final void b(CrashType r3, AttachUserData r4) {
        if (r3 != CrashType.ALL) goto L6;
        f(CrashType.LAUNCH, r4);
        f(CrashType.JAVA, r4);
        f(CrashType.CUSTOM_JAVA, r4);
        f(CrashType.NATIVE, r4);
        f(CrashType.ANR, r4);
        f(CrashType.DART, r4);
        return;
    L6:
        f(r3, r4);
    }

    @Nullable
    public final List<AttachUserData> a(CrashType r3) {
        return this.f23799a.get(r3);
    }

    @Nullable
    public final List<AttachUserData> b(CrashType r3) {
        return this.f23800b.get(r3);
    }

    final void a(Map<? extends String, ? extends String> r3) {
        this.f23801c.putAll(r3);
    }

    @Nullable
    public final ICrashFilter b() {
        return this.f23802d;
    }

    public static JSONArray b(JSONArray r5) {
        if (r5.length() > 384) goto L5;
        return r5;
    L5:
        JSONArray r3 = new JSONArray();
        int r4 = 0;
    L6:
        int r6 = 256;
        if (r4 >= 256) goto L9;
        r3.put(r5.opt(r4));
        r4 = r4 + 1;
    L9:
        if (r6 >= 384) goto L11;
        r3.put(r5.opt(r5.length() - (384 - r6)));
        r6 = r6 + 1;
        goto L9
    L11:
        return r3;
    }

    public final Map<String, String> a() {
        return this.f23801c;
    }

    final void a(ICrashFilter r3) {
        this.f23802d = r3;
    }

    @NonNull
    public static File a(String r5, int r6, int r7) {
        File r3 = new File(j.a(e.g(), r5), "logcat.txt");
        if (r3.exists() == true) goto L5;
    L7:
        r3.getParentFile().mkdirs();
        r3.createNewFile();     // Catch: IOException -> L11
    L9:
        NativeImpl.a(r3.getAbsolutePath(), String.valueOf(r6), String.valueOf(r7));
        return r3;
    L5:
        if (r3.length() <= 0) goto L7;
        return r3;
    }

    @Nullable
    public static JSONObject b(JSONObject r4, String... r5) {
        if (r4 != null) goto L6;
        a("JSONUtil", "err get JsonFromParent: null json", new RuntimeException());
        return null;
    L6:
        int r3 = 0;
    L8:
        if (r3 >= (r5.length - 1)) goto L14;
        r4 = r4.optJSONObject(r5[r3]);
        if (r4 == null) goto L11;
        r3 = r3 + 1;
        goto L8
    L11:
        a("JSONUtil", "err get json: not found node:" + r5[r3]);
        return null;
    L14:
        return r4;
    }

    public static void a(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void a(ZipFile r3) {
        if (r3 != null) goto L7;
        return;
    L7:
        r3.close();     // Catch: IOException -> L6
        return;
    }

    public static void a(String r3) {
        com.apm.insight.h.a.a("android.os.FileUtils", "setPermissions", new Object[]{r3, Integer.valueOf(FacebookRequestErrorClassification.ESC_APP_INACTIVE), -1, -1});
    }

    public static void b(Object r3) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.d("npth", String.valueOf(r3));
        return;
    }

    public static boolean a(JSONObject r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean a(JSONArray r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    public static void b(Throwable r3) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.w("npth", "NPTH Catch Error", r3);
        return;
    }

    @Nullable
    public static String a(JSONObject r3, String... r4) {
        JSONObject r5 = b(r3, r4);
        if (r5 != null) goto L6;
        return null;
    L6:
        String r6 = r5.optString(r4[1]);
        a("ApmConfig", "normal get configArray: " + r4[1] + " : " + r6);
        return r6;
    }

    public static boolean b(String r3) {
        System.loadLibrary(r3);     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static int a(JSONObject r3, int r4, String... r5) {
        JSONObject r6 = b(r3, r5);
        if (r6 != null) goto L5;
        return r4;
    L5:
        int r7 = r6.optInt(r5[r5.length - 1], r4);
        a("JSONUtil", "normal get jsonInt: " + r5[r5.length - 1] + " : " + r7);
        return r7;
    }

    public static boolean a(JSONObject r3, String r4) {
        if (a(r3) == false) goto L5;
        return true;
    L5:
        if (a(r3.optJSONArray(r4)) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static void a(JSONObject r3, JSONObject r4) {
        Iterator<String> r5 = r4.keys();
    L11:
        if (r5.hasNext() == false) goto L18;
        String r6 = r5.next();     // Catch: Throwable -> L10
        if (r3.has(r6) == true) goto L11;
        r3.put(r6, r4.opt(r6));     // Catch: Throwable -> L10
    L18:
        return;
    }

    @Nullable
    public static JSONArray a(String[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        JSONArray r3 = new JSONArray();
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        r3.put(r4[r6]);
        r6 = r6 + 1;
        goto L6
    L8:
        return r3;
    }

    public static void a(Object r3) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.i("npth", String.valueOf(r3));
        return;
    }

    public static void a(Throwable r3) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.e("npth", "NPTH Catch Error", r3);
        return;
    }

    private static void a(String r3, Object r4, Throwable r5) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.e("npth", r3 + " " + r4, r5);
        return;
    }

    public static void a(String r3, Object r4) {
        if (e.i().isDebugMode() == false) goto L6;
        Log.i("npth", r3 + " " + r4);
        return;
    }

    public static void a(com.apm.insight.entity.a r6, Header r7, CrashType r8) {
        if (r6 == null) goto L25;
        JSONObject r9 = r6.c();
        if (r9 == null) goto L26;
        if (r8 == null) goto L30;
        long r3 = r9.optLong("crash_time");
        String r4 = e.c().a();
        if (r3 > 0) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(r8.getName()) == true) goto L28;
        String r10 = "android__" + r4 + "_" + r3 + "_" + r8;     // Catch: JSONException -> L21
        if (r7 == null) goto L19;
        JSONObject r11 = r7.f();     // Catch: JSONException -> L21
        if (r11 == null) goto L29;
        r11.put("unique_key", r10);     // Catch: JSONException -> L21
        return;
    L29:
        return;
    L19:
        r9.put("unique_key", r10);     // Catch: JSONException -> L21
        return;
    L21:
        e = move-exception;
        e.printStackTrace();
        return;
    L28:
        return;
    L30:
        return;
    L26:
        return;
    }
}
