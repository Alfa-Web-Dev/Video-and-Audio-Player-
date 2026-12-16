package org.junit.internal.management;

import java.lang.reflect.Method;
import org.junit.internal.Classes;

/* JADX INFO: loaded from: classes7.dex */
final class ReflectiveThreadMXBean implements ThreadMXBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f99336a;

    private static final class Holder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Method f99337a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Method f99338b = null;

        static {
            Method r3 = null;
            Class r4 = Classes.a("java.lang.management.ThreadMXBean");     // Catch: Throwable -> L6
            Method r5 = r4.getMethod("getThreadCpuTime", new Class[]{Long.TYPE});     // Catch: Throwable -> L6
            r3 = r4.getMethod("isThreadCpuTimeSupported", null);     // Catch: Throwable -> L9
        L7:
            f99337a = r5;
            f99338b = r3;
            return;
        L6:
            r5 = null;
            goto L7
        }
    }

    ReflectiveThreadMXBean(Object r3) {
        this.f99336a = r3;
    }

    @Override // org.junit.internal.management.ThreadMXBean
    public boolean a() {
        Method r3 = Holder.f99338b;
        if (r3 != null) goto L9;
        return false;
    L9:
        return ((Boolean) r3.invoke(this.f99336a, null)).booleanValue();
    L11:
        return false;
    }

    @Override // org.junit.internal.management.ThreadMXBean
    public long b(long r4) {
        Method r3 = Holder.f99337a;
        if (r3 == null) goto L16;
        return ((Long) r3.invoke(this.f99336a, new Object[]{Long.valueOf(r4)})).longValue();
    L10:
        e = move-exception;
        throw new UnsupportedOperationException("Unable to access ThreadMXBean", e);
    L16:
        throw new UnsupportedOperationException("Unable to access ThreadMXBean");
    }
}
