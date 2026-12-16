package com.apm.insight.l;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24140a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f24141b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Field f24142c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f24143d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f24144e = false;

    static {
    }

    private static long a(int r3) {
        if (r3 >= 0) goto L6;
        return 0;
    L6:
        return ((long) r3) << 10;
    }

    public static boolean b(Context r4) {
        String r3 = b();
        if (r3 == null) goto L8;
        if (r3.contains(":") == false) goto L8;
        return false;
    L8:
        if (r3 != null) goto L10;
    L12:
        if (r3 != null) goto L14;
    L16:
        return false;
    L14:
        if (r3.equals(r4.getApplicationInfo().processName) == false) goto L16;
        return true;
    L10:
        if (r3.equals(r4.getPackageName()) == false) goto L12;
        return true;
    }

    private static String c() {
        if (Build.VERSION.SDK_INT < 28) goto L12;
        return o.a();
    L6:
        th = move-exception;
        th.printStackTrace();
        return null;
    L12:
        return null;
    }

    private static String d() {
        Method r3 = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        return (String) r3.invoke(null, null);
    L5:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    private static String e() {
        BufferedReader r3 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));     // Catch: Throwable -> L11
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L14
    L5:
        int r5 = r3.read();     // Catch: Throwable -> L14
        if (r5 <= 0) goto L8;
        r4.append((char) r5);     // Catch: Throwable -> L14
        goto L5
    L8:
        String r6 = r4.toString();     // Catch: Throwable -> L14
        com.apm.insight.a.a(r3);
        return r6;
    L12:
        com.apm.insight.a.a(r3);
        return null;
    L11:
        r3 = null;
        goto L12
    }

    public static boolean a() {
        return com.apm.insight.runtime.a.b.d().f();
    }

    public static ActivityManager.ProcessErrorStateInfo a(Context r5) {
        ActivityManager r6 = (ActivityManager) r5.getSystemService("activity");
        if (r6 != null) goto L5;
        return null;
    L5:
        int r3 = Process.myPid();
        List<ActivityManager.ProcessErrorStateInfo> r7 = r6.getProcessesInErrorState();
        if (r7 == null) goto L15;
        Iterator<ActivityManager.ProcessErrorStateInfo> r8 = r7.iterator();
    L9:
        if (r8.hasNext() == false) goto L15;
        ActivityManager.ProcessErrorStateInfo r4 = r8.next();
        if (r4.pid != r3) goto L9;
        if (r4.condition != 2) goto L9;
        return r4;
    L15:
        return null;
    }

    public static String c(Context r3) {
        Class<?> r4 = e(r3);
        if (f24142c != null) goto L6;
        if (r4 == null) goto L6;
        f24142c = r4.getDeclaredField("VERSION_NAME");     // Catch: NoSuchFieldException -> L13
    L6:
        Field r5 = f24142c;
        if (r5 != null) goto L15;
        return "";
    L15:
        return String.valueOf(r5.get(null));
    L19:
        return "";
    }

    public static String b() {
        if (TextUtils.isEmpty(f24140a) == false) goto L5;
        String r3 = c();
        f24140a = r3;
        if (TextUtils.isEmpty(r3) == false) goto L9;
        String r4 = d();
        f24140a = r4;
        if (TextUtils.isEmpty(r4) == false) goto L13;
        String r5 = e();
        f24140a = r5;
        if (r5 != null) goto L18;
        f24140a = "";
    L18:
        return f24140a;
    L13:
        return f24140a;
    L9:
        return f24140a;
    L5:
        return f24140a;
    }

    public static int d(Context r3) {
        Class<?> r4 = e(r3);
        if (f24143d != null) goto L6;
        if (r4 == null) goto L6;
        f24143d = r4.getDeclaredField("VERSION_CODE");     // Catch: NoSuchFieldException -> L13
    L6:
        Field r5 = f24143d;
        if (r5 != null) goto L15;
        return -1;
    L15:
        return ((Integer) r5.get(null)).intValue();
    L19:
        return -1;
    }

    public static void a(String r3) {
        f24140a = r3;
    }

    private static Class<?> e(Context r3) {
        if (f24141b != null) goto L9;
        if (f24144e == true) goto L9;
        f24141b = Class.forName(r3.getPackageName() + ".BuildConfig");     // Catch: ClassNotFoundException -> L10
    L7:
        f24144e = true;
    L9:
        return f24141b;
    }

    public static void a(Context r12, JSONObject r13) {
        Debug.MemoryInfo r3 = new Debug.MemoryInfo();     // Catch: Throwable -> L23
        Debug.getMemoryInfo(r3);     // Catch: Throwable -> L23
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L23
        r4.put("dalvikPrivateDirty", a(r3.dalvikPrivateDirty));     // Catch: Throwable -> L23
        r4.put("dalvikPss", a(r3.dalvikPss));     // Catch: Throwable -> L23
        r4.put("dalvikSharedDirty", a(r3.dalvikSharedDirty));     // Catch: Throwable -> L23
        r4.put("nativePrivateDirty", a(r3.nativePrivateDirty));     // Catch: Throwable -> L23
        r4.put("nativePss", a(r3.nativePss));     // Catch: Throwable -> L23
        r4.put("nativeSharedDirty", a(r3.nativeSharedDirty));     // Catch: Throwable -> L23
        r4.put("otherPrivateDirty", a(r3.otherPrivateDirty));     // Catch: Throwable -> L23
        r4.put("otherPss", a(r3.otherPss));     // Catch: Throwable -> L23
        r4.put("otherSharedDirty", r3.otherSharedDirty);     // Catch: Throwable -> L23
        String r5 = r3.getMemoryStat("summary.graphics");     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r5) == true) goto L7;
        r4.put("summary.graphics", a(Integer.parseInt(r5)));     // Catch: Throwable -> L22
    L7:
        r4.put("totalPrivateClean", c.a(r3));     // Catch: Throwable -> L23
        r4.put("totalPrivateDirty", r3.getTotalPrivateDirty());     // Catch: Throwable -> L23
        r4.put("totalPss", a(r3.getTotalPss()));     // Catch: Throwable -> L23
        r4.put("totalSharedClean", c.b(r3));     // Catch: Throwable -> L23
        r4.put("totalSharedDirty", a(r3.getTotalSharedDirty()));     // Catch: Throwable -> L23
        r4.put("totalSwappablePss", a(c.c(r3)));     // Catch: Throwable -> L23
        r13.put("memory_info", r4);     // Catch: Throwable -> L23
        ActivityManager r14 = (ActivityManager) r12.getSystemService("activity");     // Catch: Throwable -> L23
        if (r14 == null) goto L10;
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L23
        ActivityManager.MemoryInfo r7 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L23
        r14.getMemoryInfo(r7);     // Catch: Throwable -> L23
        r6.put("availMem", r7.availMem);     // Catch: Throwable -> L23
        r6.put("lowMemory", r7.lowMemory);     // Catch: Throwable -> L23
        r6.put("threshold", r7.threshold);     // Catch: Throwable -> L23
        r6.put("totalMem", i.a(r7));     // Catch: Throwable -> L23
        r13.put("sys_memory_info", r6);     // Catch: Throwable -> L23
    L10:
        JSONObject r8 = new JSONObject();     // Catch: Throwable -> L23
        boolean r9 = false;
        if (Debug.getNativeHeapAllocatedSize() <= 209715200) goto L13;
        boolean r10 = true;
    L14:
        com.apm.insight.entity.a.a(r13, "filters", "native_heap_leak", String.valueOf(r10));     // Catch: Throwable -> L23
        r8.put("native_heap_size", Debug.getNativeHeapSize());     // Catch: Throwable -> L23
        r8.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());     // Catch: Throwable -> L23
        r8.put("native_heap_free_size", Debug.getNativeHeapFreeSize());     // Catch: Throwable -> L23
        Runtime r11 = Runtime.getRuntime();     // Catch: Throwable -> L23
        long r15 = r11.maxMemory();     // Catch: Throwable -> L23
        long r16 = r11.freeMemory();     // Catch: Throwable -> L23
        long r17 = r11.totalMemory();     // Catch: Throwable -> L23
        r8.put("max_memory", r15);     // Catch: Throwable -> L23
        r8.put("free_memory", r16);     // Catch: Throwable -> L23
        r8.put("total_memory", r17);     // Catch: Throwable -> L23
        if ((r17 - r16) <= (r15 * 0.95f)) goto L17;
        r9 = true;
    L17:
        com.apm.insight.entity.a.a(r13, "filters", "java_heap_leak", String.valueOf(r9));     // Catch: Throwable -> L23
        if (r14 == null) goto L20;
        r8.put("memory_class", r14.getMemoryClass());     // Catch: Throwable -> L23
        r8.put("large_memory_class", r14.getLargeMemoryClass());     // Catch: Throwable -> L23
    L20:
        r13.put("app_memory_info", r8);     // Catch: Throwable -> L23
        return;
    L13:
        r10 = false;
    }
}
