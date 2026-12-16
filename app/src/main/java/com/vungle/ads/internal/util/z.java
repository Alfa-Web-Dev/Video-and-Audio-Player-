package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f81492a = null;

    static {
        f81492a = new Handler(Looper.getMainLooper());
    }

    public static boolean a() {
        Looper r3 = Looper.getMainLooper();
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.isCurrentThread();
    }

    public static final void b(Function0 r3) {
        Intrinsics.h(r3, "$tmp0");
        r3.invoke();
    }

    public static void a(final Function0 r3) {
        Intrinsics.h(r3, "block");
        if (a() == false) goto L6;
        r3.invoke();
        return;
    L6:
        f81492a.post(new q2.j(r3));
    }
}
