package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.crashlytics.internal.Logger;
import com.inmobi.media.core.config.models.AdConfig;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: loaded from: classes4.dex */
public class CommonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f42034a = null;

    static final enum Architecture extends Enum<Architecture> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Architecture f42035a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Architecture f42036b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Architecture f42037c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Architecture f42038d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Architecture f42039e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Architecture f42040f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Architecture f42041g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Architecture f42042h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Architecture f42043i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Architecture f42044j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Map f42045k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final /* synthetic */ Architecture[] f42046l = null;

        static {
            Architecture r3 = new Architecture("X86_32", 0);
            f42035a = r3;
            f42036b = new Architecture("X86_64", 1);
            f42037c = new Architecture("ARM_UNKNOWN", 2);
            f42038d = new Architecture("PPC", 3);
            f42039e = new Architecture("PPC64", 4);
            Architecture r4 = new Architecture("ARMV6", 5);
            f42040f = r4;
            Architecture r5 = new Architecture("ARMV7", 6);
            f42041g = r5;
            f42042h = new Architecture("UNKNOWN", 7);
            f42043i = new Architecture("ARMV7S", 8);
            Architecture r6 = new Architecture("ARM64", 9);
            f42044j = r6;
            f42046l = d();
            HashMap r7 = new HashMap(4);
            f42045k = r7;
            r7.put("armeabi-v7a", r5);
            r7.put("armeabi", r4);
            r7.put("arm64-v8a", r6);
            r7.put("x86", r3);
        }

        private Architecture(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Architecture[] d() {
            return new Architecture[]{f42035a, f42036b, f42037c, f42038d, f42039e, f42040f, f42041g, f42042h, f42043i, f42044j};
        }

        static Architecture h() {
            String r3 = Build.CPU_ABI;
            if (TextUtils.isEmpty(r3) == false) goto L6;
            Logger.f().i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
            return f42042h;
        L6:
            String r4 = r3.toLowerCase(Locale.US);
            Architecture r5 = (Architecture) f42045k.get(r4);
            if (r5 == null) goto L9;
            return r5;
        L9:
            return f42042h;
        }

        public static Architecture valueOf(String r3) {
            return (Architecture) Enum.valueOf(Architecture.class, r3);
        }

        public static Architecture[] values() {
            return (Architecture[]) f42046l.clone();
        }
    }

    static {
        f42034a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String A(String r3) {
        return s(r3, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public static String B(InputStream r3) {
        Scanner r4 = new Scanner(r3).useDelimiter("\\A");
    L6:
        th = move-exception;
        if (r4 != null) goto L17;
    L16:
        throw th;
    L17:
        r4.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    L4:
        if (r4.hasNext() == false) goto L8;
        String r5 = r4.next();     // Catch: Throwable -> L6
    L9:
        r4.close();
        return r5;
    L8:
        r5 = "";
        goto L9
    }

    public static long a(Context r3) {
        ActivityManager.MemoryInfo r4 = new ActivityManager.MemoryInfo();
        ((ActivityManager) r3.getSystemService("activity")).getMemoryInfo(r4);
        return r4.availMem;
    }

    public static synchronized long b(Context r3) {
        monitor-enter(CommonUtils.class);
        ActivityManager.MemoryInfo r4 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L7
        ((ActivityManager) r3.getSystemService("activity")).getMemoryInfo(r4);     // Catch: Throwable -> L7
        long r5 = r4.totalMem;     // Catch: Throwable -> L7
        monitor-exit(CommonUtils.class);
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public static long c(String r7) {
        StatFs r3 = new StatFs(r7);
        long r4 = r3.getBlockSize();
        return (((long) r3.getBlockCount()) * r4) - (r4 * ((long) r3.getAvailableBlocks()));
    }

    public static boolean d(Context r3) {
        if (e(r3, "android.permission.ACCESS_NETWORK_STATE") == false) goto L11;
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.isConnectedOrConnecting() == false) goto L12;
        return true;
    L12:
        return false;
    L11:
        return true;
    }

    public static boolean e(Context r3, String r4) {
        if (r3.checkCallingOrSelfPermission(r4) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static void f(Closeable r3, String r4) {
        if (r3 == null) goto L10;
        r3.close();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        Logger.f().e(r4, e);
        return;
    }

    public static void g(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static String h(String... r7) {
        if (r7 != null) goto L5;
    L21:
        return null;
    L5:
        if (r7.length == 0) goto L21;
        ArrayList r3 = new ArrayList();
        int r4 = r7.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L13;
        String r6 = r7[r5];
        if (r6 == null) goto L12;
        r3.add(r6.replace("-", "").toLowerCase(Locale.US));
    L12:
        r5 = r5 + 1;
        goto L8
    L13:
        Collections.sort(r3);
        StringBuilder r8 = new StringBuilder();
        Iterator r9 = r3.iterator();
    L15:
        if (r9.hasNext() == false) goto L17;
        r8.append((String) r9.next());
        goto L15
    L17:
        String r10 = r8.toString();
        if (r10.length() <= 0) goto L21;
        return A(r10);
    }

    public static boolean i(Context r3, String r4, boolean r5) {
        if (r3 == null) goto L13;
        Resources r6 = r3.getResources();
        if (r6 == null) goto L13;
        int r7 = p(r3, r4, "bool");
        if (r7 > 0) goto L8;
        int r8 = p(r3, r4, TypedValues.Custom.S_STRING);
        if (r8 <= 0) goto L13;
        return Boolean.parseBoolean(r3.getString(r8));
    L8:
        return r6.getBoolean(r7);
    L13:
        return r5;
    }

    public static List j(Context r8) {
        ArrayList r3 = new ArrayList();
        int r4 = p(r8, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int r5 = p(r8, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int r6 = p(r8, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (r4 == 0) goto L19;
        if (r5 == 0) goto L19;
        if (r6 == 0) goto L19;
        String[] r7 = r8.getResources().getStringArray(r4);
        String[] r9 = r8.getResources().getStringArray(r5);
        String[] r10 = r8.getResources().getStringArray(r6);
        if (r7.length == r10.length) goto L10;
    L17:
        Logger.f().b(String.format("Lengths did not match: %d %d %d", new Object[]{Integer.valueOf(r7.length), Integer.valueOf(r9.length), Integer.valueOf(r10.length)}));
        return r3;
    L10:
        if (r9.length != r10.length) goto L17;
        int r11 = 0;
    L14:
        if (r11 >= r10.length) goto L16;
        r3.add(new BuildIdInfo(r7[r11], r9[r11], r10[r11]));
        r11 = r11 + 1;
        goto L14
    L16:
        return r3;
    L19:
        Logger.f().b(String.format("Could not find resources: %d %d %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)}));
        return r3;
    }

    public static int k() {
        return Architecture.h().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int l() {
        boolean r3 = x();
        ?? r4 = r3;
        if (y() == false) goto L6;
        r4 = (r3 ? 1 : 0) | 2;
    L6:
        if (w() == true) goto L8;
        return r4;
    L8:
        return r4 | 4;
    }

    public static String m(Context r3) {
        int r4 = p(r3, "com.google.firebase.crashlytics.mapping_file_id", TypedValues.Custom.S_STRING);
        if (r4 != 0) goto L5;
        r4 = p(r3, "com.crashlytics.android.build_id", TypedValues.Custom.S_STRING);
    L5:
        if (r4 != 0) goto L7;
        return null;
    L7:
        return r3.getResources().getString(r4);
    }

    public static boolean n(Context r3) {
        if (x() == false) goto L6;
        return false;
    L6:
        if (((SensorManager) r3.getSystemService("sensor")).getDefaultSensor(8) == null) goto L9;
        return true;
    L9:
        return false;
    }

    public static String o(Context r3) {
        int r4 = r3.getApplicationContext().getApplicationInfo().icon;
        if (r4 <= 0) goto L12;
        String r5 = r3.getResources().getResourcePackageName(r4);     // Catch: Resources.NotFoundException -> L9
        if ("android".equals(r5) == false) goto L8;
        return r3.getPackageName();
    L8:
        return r5;
    L10:
        return r3.getPackageName();
    L12:
        return r3.getPackageName();
    }

    public static int p(Context r3, String r4, String r5) {
        return r3.getResources().getIdentifier(r4, r5, o(r3));
    }

    public static SharedPreferences q(Context r3) {
        return r3.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static String r(Context r3) {
        int r4 = p(r3, "com.google.firebase.crashlytics.version_control_info", TypedValues.Custom.S_STRING);
        if (r4 != 0) goto L7;
        return null;
    L7:
        return r3.getResources().getString(r4);
    }

    private static String s(String r3, String r4) {
        return t(r3.getBytes(), r4);
    }

    private static String t(byte[] r3, String r4) {
        MessageDigest r5 = MessageDigest.getInstance(r4);     // Catch: NoSuchAlgorithmException -> L5
        r5.update(r3);
        return u(r5.digest());
    L5:
        e = move-exception;
        Logger.f().e("Could not create hashing algorithm: " + r4 + ", returning empty string.", e);
        return "";
    }

    public static String u(byte[] r6) {
        char[] r3 = new char[r6.length * 2];
        int r4 = 0;
    L4:
        if (r4 >= r6.length) goto L7;
        byte r5 = r6[r4];
        int r7 = r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4 * 2;
        char[] r9 = f42034a;
        r3[r8] = r9[r7 >>> 4];
        r3[r8 + 1] = r9[r5 & 15];
        r4 = r4 + 1;
        goto L4
    L7:
        return new String(r3);
    }

    public static boolean v(Context r3) {
        if ((r3.getApplicationInfo().flags & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean w() {
        if (Debug.isDebuggerConnected() == false) goto L5;
        return true;
    L5:
        if (Debug.waitingForDebugger() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean x() {
        if (Build.PRODUCT.contains("sdk") == true) goto L11;
        String r3 = Build.HARDWARE;
        if (r3.contains("goldfish") == false) goto L7;
        return true;
    L7:
        if (r3.contains("ranchu") == true) goto L14;
        return false;
    L14:
        return true;
    L11:
        return true;
    }

    public static boolean y() {
        boolean r3 = x();
        String r4 = Build.TAGS;
        if (r3 == true) goto L9;
        if (r4 == null) goto L9;
        if (r4.contains("test-keys") == false) goto L9;
        return true;
    L9:
        if (new File("/system/app/Superuser.apk").exists() == false) goto L11;
        return true;
    L11:
        File r5 = new File("/system/xbin/su");
        if (r3 == false) goto L14;
        return false;
    L14:
        if (r5.exists() == false) goto L18;
        return true;
    L18:
        return false;
    }

    public static boolean z(String r3, String r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }
}
