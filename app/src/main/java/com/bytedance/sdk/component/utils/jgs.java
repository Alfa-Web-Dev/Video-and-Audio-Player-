package com.bytedance.sdk.component.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.l.o;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class jgs {
    private static String qam;

    public static String lej(Context r3) {
        String r4 = nf(r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        if (r4.contains(":") == true) goto L7;
        return r4;
    L7:
        return r4.replace(":", "_");
    }

    public static String nf(Context r3) {
        if (TextUtils.isEmpty(qam) == false) goto L5;
        String r4 = qam();
        qam = r4;
        if (TextUtils.isEmpty(r4) == false) goto L9;
        String r5 = nf();
        qam = r5;
        if (TextUtils.isEmpty(r5) == true) goto L15;
        return qam;
    L15:
        return qam;
    L9:
        return qam;
    L5:
        return qam;
    }

    public static boolean qam(Context r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getApplicationContext() != null) goto L7;
        return false;
    L7:
        return TextUtils.equals(r3.getApplicationContext().getPackageName(), nf(r3));
    }

    private static String qam() {
        if (Build.VERSION.SDK_INT < 28) goto L12;
        return o.a();
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "a/wilgavevKUQ9s=", "XOs5thaue8KOXudPgxKlO0jALJgGnnDmkFrbVI8QtCFU4A==", 53);
        return null;
    L12:
        return null;
    }

    private static String nf() {
        Method r3 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L7
        r3.setAccessible(true);     // Catch: Throwable -> L7
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L7
        if ((r4 instanceof String) == false) goto L9;
        return (String) r4;
    L9:
        return null;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "a/wilgavevKUQ9s=", "XOs5thaue8KOXudPgxKlO0jALJgGnnDmg17eS4UFuRxT/CiUBw==", 73);
        return null;
    }
}
