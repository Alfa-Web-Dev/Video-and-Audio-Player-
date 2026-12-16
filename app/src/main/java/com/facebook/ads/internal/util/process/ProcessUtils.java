package com.facebook.ads.internal.util.process;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@AnyThread
@Keep
public final class ProcessUtils {

    @Nullable
    private static String sProcessName;
    private static final AtomicBoolean sRemoteRenderingProcess = null;

    static {
        sRemoteRenderingProcess = new AtomicBoolean();
    }

    private ProcessUtils() {
    }

    @Nullable
    public static String getProcessName(Context r3) {
        monitor-enter(ProcessUtils.class);
        String r4 = sProcessName;     // Catch: Throwable -> L8
        if (r4 == null) goto L10;
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L8
        return r4;
    L10:
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L8
        if (Build.VERSION.SDK_INT >= 28) goto L14;
        Context r5 = r3.getApplicationContext();
        if ((r5 instanceof Application) == false) goto L25;
        String r6 = getProcessNameViaReflection((Application) r5);
        monitor-enter(ProcessUtils.class);
        sProcessName = r6;     // Catch: Throwable -> L22
        monitor-exit(ProcessUtils.class);     // Catch: Throwable -> L22
        return r6;
    L22:
        th = move-exception;
        throw th;
    L25:
        return null;
    L14:
        return getProcessNameAPI28();
    L8:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static String getProcessNameAPI28() {
        return (String) Application.class.getMethod("getProcessName", null).invoke(null, null);
    L5:
        return null;
    }

    @Nullable
    private static String getProcessNameViaReflection(Application r4) {
        Field r3 = r4.getClass().getField("mLoadedApk");     // Catch: Exception -> L5
        r3.setAccessible(true);     // Catch: Exception -> L5
        Object r5 = r3.get(r4);     // Catch: Exception -> L5
        Field r6 = r5.getClass().getDeclaredField("mActivityThread");     // Catch: Exception -> L5
        r6.setAccessible(true);     // Catch: Exception -> L5
        Object r7 = r6.get(r5);     // Catch: Exception -> L5
        return (String) r7.getClass().getDeclaredMethod("getProcessName", null).invoke(r7, null);
    L5:
        return null;
    }

    public static String getProcessSpecificName(String r3, Context r4) {
        String r5 = r4.getPackageName();
        String r6 = getProcessName(r4);
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return r3;
    L5:
        if (r5.equals(r6) == false) goto L7;
        return r3;
    L7:
        if (r6.contains(":") == false) goto L10;
        r6 = r6.split(":")[1];
    L10:
        return r3 + "_" + r6;
    }

    public static boolean isRemoteRenderingProcess() {
        return sRemoteRenderingProcess.get();
    }

    public static void setRemoteRenderingProcess(boolean r3) {
        sRemoteRenderingProcess.set(r3);
    }
}
