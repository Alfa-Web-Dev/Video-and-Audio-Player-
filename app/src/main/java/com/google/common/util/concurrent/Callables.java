package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Callables {
    public static /* synthetic */ void a(Supplier r3, Runnable r4) {
        Thread r5 = Thread.currentThread();
        String r6 = r5.getName();
        boolean r7 = e((String) r3.get(), r5);
        r4.run();     // Catch: Throwable -> L7
        if (r7 == false) goto L13;
        e(r6, r5);
        return;
    L13:
        return;
    L7:
        th = move-exception;
        if (r7 == false) goto L10;
        e(r6, r5);
    L10:
        throw th;
    }

    public static /* synthetic */ Object b(Supplier r3, Callable r4) {
        Thread r5 = Thread.currentThread();
        String r6 = r5.getName();
        boolean r7 = e((String) r3.get(), r5);
        Object r8 = r4.call();     // Catch: Throwable -> L7
        if (r7 == false) goto L6;
        e(r6, r5);
    L6:
        return r8;
    L7:
        th = move-exception;
        if (r7 == false) goto L10;
        e(r6, r5);
    L10:
        throw th;
    }

    static Runnable c(final Runnable r3, final Supplier r4) {
        Preconditions.t(r4);
        Preconditions.t(r3);
        return new d(r4, r3);
    }

    static Callable d(final Callable r3, final Supplier r4) {
        Preconditions.t(r4);
        Preconditions.t(r3);
        return new c(r4, r3);
    }

    private static boolean e(String r3, Thread r4) {
        r4.setName(r3);     // Catch: SecurityException -> L5
        return true;
    L5:
        return false;
    }
}
