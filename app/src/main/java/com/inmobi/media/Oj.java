package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Oj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f47208a = null;

    static {
        f47208a = LazyKt.b(new i0.x3());
    }

    public static final void a(Runnable r3) {
        Intrinsics.h(r3, "runnable");
        ((Handler) f47208a.getValue()).post(r3);
    }

    public static final Handler a() {
        return new Handler(Looper.getMainLooper());
    }
}
