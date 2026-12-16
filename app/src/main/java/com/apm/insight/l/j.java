package com.apm.insight.l;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static File f24169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static File f24170c;

    static {
    }

    public static File a(@NonNull Context r3) {
        return new File(j(r3), "apminsight/CrashLogJava");
    }

    public static File b(@NonNull Context r3) {
        return new File(j(r3), "apminsight/CrashLogSimple");
    }

    public static File c(@NonNull Context r3) {
        return new File(j(r3), "apminsight/RuntimeContext");
    }

    public static File d(@NonNull Context r3) {
        if (f24169b != null) goto L8;
        if (r3 != null) goto L6;
        r3 = com.apm.insight.e.g();
    L6:
        f24169b = new File(j(r3), "apminsight/CrashLogNative");
    L8:
        return f24169b;
    }

    public static File e(@NonNull Context r3) {
        if (f24170c != null) goto L6;
        f24170c = new File(j(r3) + "/apminsight/CrashCommonLog/" + com.apm.insight.e.f());
    L6:
        return f24170c;
    }

    public static File f(Context r3) {
        return new File(j(r3), "apminsight/CrashCommonLog");
    }

    public static File g(Context r3) {
        return new File(j(r3), "apminsight/issueCrashTimes");
    }

    public static File h(Context r3) {
        return new File(j(r3) + "/apminsight/issueCrashTimes/current.times");
    }

    public static File i(@NonNull Context r3) {
        return new File(j(r3), "apminsight/alogCrash");
    }

    public static File j(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "threads.txt");
    }

    public static File k(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "meminfo.txt");
    }

    public static File l(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "pthreads.txt");
    }

    public static File m(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "rountines.txt");
    }

    public static File n(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "leakd_threads.txt");
    }

    public static File o(File r3) {
        return new File(r3, "abortmsg.txt");
    }

    public static File a() {
        File r3 = f24169b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return d(com.apm.insight.e.g());
    }

    public static String b() {
        return "anr_" + com.apm.insight.e.e();
    }

    public static String c() {
        return String.format("ensure_%s", new Object[]{com.apm.insight.e.e()});
    }

    public static File f(File r3) {
        return new File(r3, "upload.json");
    }

    public static File g(File r3) {
        return new File(r3, "javastack.txt");
    }

    public static File h(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "logcat.txt");
    }

    public static File i(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "fds.txt");
    }

    public static String j(@NonNull Context r3) {
        if (TextUtils.isEmpty(f24168a) == false) goto L9;
        f24168a = r3.getFilesDir().getAbsolutePath();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        f24168a = "/sdcard/";
        e.printStackTrace();
    L9:
        return f24168a;
    }

    public static File b(File r3) {
        return new File(r3, "tombstone.txt");
    }

    public static File c(File r3) {
        return new File(r3, "header.bin");
    }

    public static File f(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "rountines.txt");
    }

    public static File g(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "leakd_threads.txt");
    }

    public static File a(@NonNull Context r3, String r4) {
        return new File(j(r3) + "/apminsight/CrashCommonLog/" + r4);
    }

    public static File b(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "fds.txt");
    }

    public static File c(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "threads.txt");
    }

    public static File e(File r3) {
        return new File(r3, "callback.json");
    }

    public static String a(String r3) {
        return "dart_".concat(String.valueOf(r3));
    }

    public static File d(File r3) {
        return new File(a(com.apm.insight.e.g(), r3.getName()), "maps.txt");
    }

    public static File e(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "pthreads.txt");
    }

    public static File a(File r3, String r4) {
        return new File(r3, r3.getName() + r4);
    }

    public static File d(String r3) {
        return new File(a(com.apm.insight.e.g(), r3), "meminfo.txt");
    }

    public static File a(File r3) {
        return new File(r3, "flog.txt");
    }
}
