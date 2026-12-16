package org.chromium.net.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Trace;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class zzab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zzad f98563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f98564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f98565c = null;

    static {
        f98565c = new Object();
    }

    public static zzad a(Context r7, String r8, boolean r9, boolean r10) {
        Object r11 = f98565c;
        monitor-enter(r11);
        String r3 = f98564b;     // Catch: Throwable -> L12
        if (r3 != null) goto L8;
    L14:
        zzad r4 = f98563a;     // Catch: Throwable -> L12
        if (r4 == null) goto L18;
        monitor-exit(r11);     // Catch: Throwable -> L12
        return r4;
    L18:
        f98564b = "155.0.8059.16";     // Catch: Throwable -> L12
        zzd.b("HttpFlagsLoader#getHttpFlags loading flags");     // Catch: Throwable -> L12
    L24:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L92
    L94:
        throw th;     // Catch: Throwable -> L12
    L92:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L12
        goto L94
    L20:
        zzaa r5 = null;
        if (org.chromium.net.impl.zzbe.c(r7) == true) goto L101;
        org.chromium.base.zzn.a("HttpFlagsLoader", "Not loading HTTP flags because they are disabled in the manifest", new Object[0]);     // Catch: Throwable -> L24
    L77:
        if (r5 != null) goto L79;
        r5 = (zzaa) zzaa.z().f();     // Catch: Throwable -> L24
    L79:
        zzad r12 = zzad.b(r5, r7.getPackageName(), "155.0.8059.16", r10);     // Catch: Throwable -> L24
        f98563a = r12;     // Catch: Throwable -> L24
        zzac r13 = (zzac) r12.a().get("Cronet_log_me");     // Catch: Throwable -> L24
        if (r13 != null) goto L82;
    L86:
        zzad r14 = f98563a;     // Catch: Throwable -> L24
        Trace.endSection();     // Catch: Throwable -> L12
        monitor-exit(r11);     // Catch: Throwable -> L12
        return r14;
    L82:
        if (r9 == false) goto L84;
        String r15 = "API";
    L85:
        Log.i("cn_HttpFlagsLoader", String.format("HTTP flags log line (%s): %s", new Object[]{r15, r13.d()}));     // Catch: Throwable -> L24
        goto L86
    L84:
        r15 = "Impl";
        goto L85
    L101:
        zzd.b("HttpFlagsLoader#getProviderApplicationInfo");     // Catch: Throwable -> L24 RuntimeException -> L32
        ResolveInfo r6 = r7.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);     // Catch: Throwable -> L34
        if (r6 != null) goto L36;
        Log.i("cn_HttpFlagsLoader", "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");     // Catch: Throwable -> L34
        Trace.endSection();     // Catch: Throwable -> L24 RuntimeException -> L32
        ApplicationInfo r16 = null;
    L38:
        if (r16 == null) goto L77;
        org.chromium.base.zzn.a("HttpFlagsLoader", "Found application exporting HTTP flags: %s", new Object[]{r16.packageName});     // Catch: Throwable -> L24 RuntimeException -> L32
        File r17 = new File(new File(new File(r16.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");     // Catch: Throwable -> L24 RuntimeException -> L32
        org.chromium.base.zzn.a("HttpFlagsLoader", "HTTP flags file path: %s", new Object[]{r17.getAbsolutePath()});     // Catch: Throwable -> L24 RuntimeException -> L32
        zzd.b("HttpFlagsLoader#loadFlagsFile");     // Catch: Throwable -> L24 RuntimeException -> L32
        FileInputStream r18 = new FileInputStream(r17);     // Catch: Throwable -> L46 IOException -> L48 FileNotFoundException -> L58
        zzaa r19 = zzaa.B(r18);     // Catch: Throwable -> L50
        r18.close();     // Catch: Throwable -> L46 IOException -> L48 FileNotFoundException -> L58
        Trace.endSection();     // Catch: Throwable -> L24 RuntimeException -> L32
    L60:
        if (r19 == null) goto L77;
        if (Log.isLoggable("HttpFlagsLoader", 3) == false) goto L65;
        org.chromium.base.zzn.a("HttpFlagsLoader", "Successfully loaded HTTP flags: %s", new Object[]{r19});     // Catch: Throwable -> L24 RuntimeException -> L32
    L65:
        r5 = r19;
    L50:
        th = move-exception;
        r18.close();     // Catch: Throwable -> L53
    L55:
        throw th;     // Catch: Throwable -> L46 IOException -> L48 FileNotFoundException -> L58
    L53:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L46 IOException -> L48 FileNotFoundException -> L58
    L46:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L68
    L70:
        throw th;     // Catch: Throwable -> L24 RuntimeException -> L32
    L68:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L24 RuntimeException -> L32
    L58:
        Log.i("cn_HttpFlagsLoader", String.format("HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", new Object[]{r17.getPath()}));     // Catch: Throwable -> L46
        Trace.endSection();     // Catch: Throwable -> L24 RuntimeException -> L32
        r19 = null;
    L48:
        e = move-exception;
        throw new RuntimeException("Unable to read HTTP flags file", e);     // Catch: Throwable -> L46
    L36:
        r16 = r6.serviceInfo.applicationInfo;     // Catch: Throwable -> L34
        Trace.endSection();     // Catch: Throwable -> L24 RuntimeException -> L32
    L34:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L73
    L75:
        throw th;     // Catch: Throwable -> L24 RuntimeException -> L32
    L73:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L24 RuntimeException -> L32
    L32:
        e = move-exception;
        Log.i("cn_HttpFlagsLoader", "Unable to load HTTP flags file", e);     // Catch: Throwable -> L24
        goto L77
    L8:
        if ("155.0.8059.16".equals(r3) == true) goto L14;
        throw new IllegalStateException("getHttpFlags() called multiple times with different versions");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
