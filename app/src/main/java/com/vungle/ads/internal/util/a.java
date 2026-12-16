package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static void a(b r3) {
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        d.a(d.f81451f, r3);
    }

    public static void b(b r3) {
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        d.f81451f.a(r3);
    }

    public static void a(Context r3) {
        Intrinsics.h(r3, "context");
        d.a(d.f81451f, r3);
    }

    public static boolean a() {
        return d.a(d.f81451f);
    }

    public static boolean a(Context r3, Intent r4, Intent r5, com.vungle.ads.internal.ui.m r6) {
        Intrinsics.h(r3, "context");
        d r7 = d.f81451f;
        if (d.a(r7) == true) goto L5;
        d.a(r7, new c(new WeakReference(r3), r4, r5, r6));
        return false;
    L5:
        return d.a(r7, r3, r4, r5, r6);
    }
}
