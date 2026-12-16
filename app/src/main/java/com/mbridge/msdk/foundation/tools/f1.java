package com.mbridge.msdk.foundation.tools;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f54157a = null;

    static {
        f54157a = new AtomicInteger(1);
    }

    public static void a(View r3) {
        if (r3 == null) goto L7;
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r4).removeView(r3);
        return;
    L8:
        return;
    }

    public static void b(Window r3) {
        if (r3 == null) goto L10;
        r3.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.b("ViewUtil", th.getMessage());
        return;
    }

    public static void c(Window r3) {
        if (r3 == null) goto L16;
        int r4 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L11
        if (r4 < 28) goto L17;
        WindowManager.LayoutParams r5 = r3.getAttributes();     // Catch: Throwable -> L11
        if (r4 < 30) goto L8;
        androidx.activity.n.a(r5, 3);     // Catch: Throwable -> L11
    L9:
        r3.setAttributes(r5);     // Catch: Throwable -> L11
        return;
    L8:
        androidx.activity.n.a(r5, 1);     // Catch: Throwable -> L11
        goto L9
    L17:
        return;
    L11:
        th = move-exception;
        q0.b("ViewUtil", th.getMessage());
        return;
    }

    public static void d(Window r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.requestFeature(1);     // Catch: Throwable -> L6
        r3.setFlags(1024, 1024);     // Catch: Throwable -> L6
        r3.addFlags(512);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.b("ViewUtil", th.getMessage());
    }

    public static void a(Window r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.addFlags(67108864);     // Catch: Throwable -> L6
        r3.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.b("ViewUtil", th.getMessage());
    }
}
