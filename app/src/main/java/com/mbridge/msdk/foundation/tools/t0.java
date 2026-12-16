package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f54241a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f54242b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f54243c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f54244d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f54245e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t0.b();
        }
    }

    static {
    }

    public static void a(Context r3) {
        if (r3 == null) goto L21;
    L13:
        e = move-exception;
        q0.b("SameSDCardTool", e.getMessage());
        return;
    L5:
        if (f54242b == true) goto L20;
        f54242b = true;     // Catch: Exception -> L13
        File r4 = r3.getExternalFilesDir(null);     // Catch: Exception -> L13
        if (r4 == null) goto L18;
        f54241a = r4.getAbsolutePath();     // Catch: Exception -> L13
    L18:
        b(r3);     // Catch: Exception -> L11
        return;
    L11:
        b(r3);     // Catch: Exception -> L13
        return;
    L20:
        return;
    }

    private static void b(Context r3) {
        if (TextUtils.isEmpty(f54241a) == false) goto L8;
        File r4 = r3.getExternalFilesDir(null);
        if (r4 == null) goto L8;
        f54241a = r4.getAbsolutePath();
    L8:
        if (TextUtils.isEmpty(f54241a) == true) goto L10;
        com.mbridge.msdk.foundation.same.directory.e.a(new com.mbridge.msdk.foundation.same.directory.d(f54241a));
        com.mbridge.msdk.foundation.same.directory.e.b().a();
    L10:
        b();
    }

    public static int c() {
        return f54244d;
    }

    public static int a() {
        if ((System.currentTimeMillis() - f54245e) <= 1800000) goto L6;
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a());
    L6:
        return f54243c;
    }

    public static void b() {
        StatFs r3 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L4
        long r4 = r3.getBlockSize();     // Catch: Exception -> L4
        long r5 = r3.getAvailableBlocks();     // Catch: Exception -> L4
        f54244d = Long.valueOf(((((long) r3.getBlockCount()) * r4) / 1000) / 1000).intValue();     // Catch: Exception -> L4
        f54243c = Long.valueOf(((r5 * r4) / 1000) / 1000).intValue();     // Catch: Exception -> L4
        f54245e = System.currentTimeMillis();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q0.b("SameSDCardTool", e.getMessage());
    }
}
