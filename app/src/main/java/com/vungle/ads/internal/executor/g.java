package com.vungle.ads.internal.executor;

import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public g() {
    }

    public static final h a(Runnable r3, Runnable r4) {
        int r5 = j.f80575b;
        if ((r3 instanceof com.vungle.ads.internal.task.i) == false) goto L7;
        return new e(r3, r4);
    L7:
        return new f(r3, r4);
    }

    public static Callable b(final Callable r3, final i r4) {
        return new g2.a(r3, r4);
    }

    public static final /* synthetic */ Callable a(Callable r3, i r4) {
        return b(r3, r4);
    }

    public static final Object a(Callable r3, Function0 r4) {
        Intrinsics.h(r3, "$command");
        Intrinsics.h(r4, "$failFallback");
        return r3.call();
    L5:
        r4.invoke();
        return null;
    }
}
