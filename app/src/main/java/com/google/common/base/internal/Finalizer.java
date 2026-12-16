package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Finalizer implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f35840d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Constructor f35841e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Field f35842f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f35843g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f35844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PhantomReference f35845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue f35846c;

    static {
        f35840d = Logger.getLogger(Finalizer.class.getName());
        Constructor r3 = c();
        f35841e = r3;
        if (r3 != null) goto L5;
        Field r4 = e();
    L6:
        f35842f = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }

    private boolean a(Reference r3) {
        Method r4 = d();
        if (r4 != null) goto L6;
        return false;
    L6:
        if (b(r3, r4) == true) goto L8;
        return false;
    L8:
        Reference r5 = this.f35846c.poll();
        if (r5 == null) goto L10;
        if (b(r5, r4) == true) goto L8;
        return false;
    L10:
        return true;
    }

    private boolean b(Reference r3, Method r4) {
        r3.clear();
        if (r3 != this.f35845b) goto L13;
        return false;
    L13:
        r4.invoke(r3, null);     // Catch: Throwable -> L9
        return true;
    L9:
        th = move-exception;
        f35840d.log(Level.SEVERE, "Error cleaning up after reference.", th);
        return true;
    }

    private static Constructor c() {
        return Thread.class.getConstructor(new Class[]{ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE});
    L4:
        return null;
    }

    private Method d() {
        Class r3 = (Class) this.f35844a.get();
        if (r3 != null) goto L10;
        return null;
    L10:
        return r3.getMethod("finalizeReferent", null);
    L7:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static Field e() {
        Field r3 = Thread.class.getDeclaredField("inheritableThreadLocals");     // Catch: Throwable -> L4
        r3.setAccessible(true);     // Catch: Throwable -> L4
        return r3;
    L4:
        f35840d.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
    L6:
        if (a(this.f35846c.remove()) == true) goto L6;
    }
}
