package com.bytedance.qam.qam.nf;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.l.o;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f25993a;

    private static String a() {
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        return null;
    L9:
        return o.a();
    L11:
        return null;
    }

    public static String b() {
        if (TextUtils.isEmpty(f25993a) == false) goto L5;
        String r3 = a();
        f25993a = r3;
        if (TextUtils.isEmpty(r3) == false) goto L9;
        String r4 = d();
        f25993a = r4;
        if (TextUtils.isEmpty(r4) == true) goto L15;
        return f25993a;
    L15:
        return f25993a;
    L9:
        return f25993a;
    L5:
        return f25993a;
    }

    public static String c() {
        String r3 = b();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return r3;
    L5:
        if (r3.contains(":") == true) goto L7;
        return r3;
    L7:
        return r3.replace(":", "_");
    }

    private static String d() {
        Method r3 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L8
        r3.setAccessible(true);     // Catch: Throwable -> L8
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L8
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        return null;
    }
}
