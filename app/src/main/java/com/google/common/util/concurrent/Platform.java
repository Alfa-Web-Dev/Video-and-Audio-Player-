package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class Platform {
    static boolean a(Throwable r3, Class r4) {
        return r4.isInstance(r3);
    }

    static void b(Throwable r3) {
        Preconditions.t(r3);
        if ((r3 instanceof InterruptedException) == false) goto L6;
        Thread.currentThread().interrupt();
        return;
    }
}
