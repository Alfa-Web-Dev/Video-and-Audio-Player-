package com.apm.insight.l;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public static JSONObject a() {
        JSONObject r3 = new JSONObject();
        r3.put("inner_free", b());     // Catch: Throwable -> L5
        r3.put("inner_total", c());     // Catch: Throwable -> L5
        r3.put("sdcard_free", f());     // Catch: Throwable -> L5
        r3.put("sdcard_total", g());     // Catch: Throwable -> L5
        r3.put("inner_free_real", d());     // Catch: Throwable -> L5
        r3.put("inner_total_real", e());     // Catch: Throwable -> L5
    L4:
        return r3;
    }

    private static long b() {
        return b(Environment.getRootDirectory());
    L4:
        return 0;
    }

    private static long c() {
        return a(Environment.getRootDirectory());
    L4:
        return 0;
    }

    private static long d() {
        return b(com.apm.insight.e.g().getFilesDir());
    L4:
        return 0;
    }

    private static long e() {
        return a(com.apm.insight.e.g().getFilesDir());
    L4:
        return 0;
    }

    private static long f() {
        if (h() == false) goto L6;
        return Environment.getExternalStorageDirectory().getFreeSpace();
    L6:
        return 0;
    L11:
        return 0;
    }

    private static long g() {
        if (h() == false) goto L6;
        return Environment.getExternalStorageDirectory().getTotalSpace();
    L6:
        return 0;
    L11:
        return 0;
    }

    private static boolean h() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static long b(File r3) {
        return new StatFs(r3.getPath()).getFreeBytes();
    L4:
        return 0;
    }

    private static long a(File r3) {
        return new StatFs(r3.getPath()).getTotalBytes();
    L4:
        return 0;
    }
}
