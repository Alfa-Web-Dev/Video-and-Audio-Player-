package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class SimpleTimeLimiter implements TimeLimiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f38322a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.SimpleTimeLimiter$1, reason: invalid class name */
    class AnonymousClass1 implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f38323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f38324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeUnit f38325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f38326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SimpleTimeLimiter f38327e;

        public static /* synthetic */ Object a(Method r3, Object r4, Object[] r5) {
            return r3.invoke(r4, r5);
        L4:
            e = move-exception;
            throw SimpleTimeLimiter.b(e, false);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r7, final Method r8, final Object[] r9) {
            final Object r10 = this.f38323a;
            Callable r3 = new k(r8, r10, r9);
            return SimpleTimeLimiter.a(this.f38327e, r3, this.f38324b, this.f38325c, this.f38326d.contains(r8));
        }
    }

    static /* synthetic */ Object a(SimpleTimeLimiter r3, Callable r4, long r5, TimeUnit r6, boolean r7) {
        return r3.c(r4, r5, r6, r7);
    }

    static /* synthetic */ Exception b(Exception r3, boolean r4) {
        return e(r3, r4);
    }

    private Object c(Callable r3, long r4, TimeUnit r5, boolean r6) {
        Preconditions.t(r3);
        Preconditions.t(r5);
        d(r4);
        Future r7 = this.f38322a.submit(r3);
        if (r6 == false) goto L13;
        return r7.get(r4, r5);
    L13:
        return Uninterruptibles.b(r7, r4, r5);
    L10:
        e = move-exception;
        r7.cancel(true);
        throw e;
    L8:
        e = move-exception;
        throw e(e, true);
    L6:
        e = move-exception;
        r7.cancel(true);
        throw new UncheckedTimeoutException(e);
    }

    private static void d(long r3) {
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.i(r4, "timeout must be positive: %s", r3);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private static Exception e(Exception r3, boolean r4) {
        Throwable r5 = r3.getCause();
        if (r5 == null) goto L15;
        if (r4 == false) goto L7;
        r5.setStackTrace((StackTraceElement[]) ObjectArrays.d(r5.getStackTrace(), r3.getStackTrace(), StackTraceElement.class));
    L7:
        if ((r5 instanceof Exception) == true) goto L14;
        if ((r5 instanceof Error) == true) goto L11;
        throw r3;
    L11:
        throw ((Error) r5);
    L14:
        throw ((Exception) r5);
    L15:
        throw r3;
    }
}
