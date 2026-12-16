package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class xp {
    private static int lej = -1;
    private static volatile ev<com.bytedance.sdk.openadsdk.sh.qam> nf;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context qam;

    private static class qam {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application qam;

        static {
            Object r3 = nf();     // Catch: Throwable -> L4
            qam = (Application) r3.getClass().getMethod("getApplication", null).invoke(r3, null);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBGyaMujRdlJjRiuLUmqAIwirHnLiUnWSYUerg==", "B+0hnA21fZk=", 132);
            com.bytedance.sdk.component.utils.vpf.qam("MyApplication", "application get failed", th);
        }

        private static Object nf() {
            Method r3 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);     // Catch: Throwable -> L5
            r3.setAccessible(true);     // Catch: Throwable -> L5
            return r3.invoke(null, null);
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBGyaMujRdlJjRiuLUmqAIwirHnLiUnWSYUerg==", "XOs5tACoYNGJXs5phAOlKV8=", 143);
            com.bytedance.sdk.component.utils.vpf.qam("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
            return null;
        }

        @Nullable
        public static Application qam() {
            return qam;
        }
    }

    static {
    }

    public xp() {
    }

    public static com.bytedance.sdk.openadsdk.rmk.nf.lej jdl() {
        if (com.bytedance.sdk.openadsdk.core.settings.no.qam() == true) goto L7;
        return com.bytedance.sdk.openadsdk.rmk.nf.sh.qam();
    L7:
        return com.bytedance.sdk.openadsdk.sh.qam.nf.qam();
    }

    public static ev<com.bytedance.sdk.openadsdk.sh.qam> lej() {
        if (nf != null) goto L16;
        monitor-enter(xp.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L11;
        nf = new as(qam);     // Catch: Throwable -> L9
    L11:
        monitor-exit(xp.class);     // Catch: Throwable -> L9
    L16:
        return nf;
    }

    public static void nf(Context r5) {
        if (qam == null) goto L5;
        return;
    L5:
        monitor-enter(xp.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L22;
        if (r5 == null) goto L27;
        qam = r5;     // Catch: Throwable -> L12
        Context r6 = r5.getApplicationContext();     // Catch: Throwable -> L12
        if (r6 == null) goto L14;
        qam = r6;     // Catch: Throwable -> L12
    L14:
        monitor-exit(xp.class);     // Catch: Throwable -> L12
        return;
    L27:
        Application r7 = qam.qam();     // Catch: Throwable -> L20
        if (r7 == null) goto L22;
        qam = r7;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBGyaMujRdlJjRiuLUk=", "SOs5tgyyfcKYXg==", 70);     // Catch: Throwable -> L12
    L22:
        monitor-exit(xp.class);     // Catch: Throwable -> L12
    }

    public static Context qam() {
        if (qam != null) goto L6;
        nf(null);
    L6:
        return qam;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.dvi sh() {
        return com.bytedance.sdk.openadsdk.core.settings.dvi.nf();
    }

    public static Context qam(Context r3) {
        if (r3 != null) goto L5;
        r3 = qam();
    L5:
        if ((r3 instanceof Application) == false) goto L7;
        return r3;
    L7:
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.getApplicationContext();
    }

    public static int nf() {
        if (lej >= 0) goto L8;
        Context r3 = qam();
        if (r3 == null) goto L8;
        lej = ViewConfiguration.get(r3).getScaledTouchSlop();
    L8:
        return lej;
    }
}
