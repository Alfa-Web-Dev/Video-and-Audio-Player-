package org.junit.internal.management;

import org.junit.internal.Classes;

/* JADX INFO: loaded from: classes7.dex */
public class ManagementFactory {

    private static final class FactoryHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Class f99331a = null;

        static {
            Class r3 = Classes.a("java.lang.management.ManagementFactory");     // Catch: ClassNotFoundException -> L4
        L5:
            f99331a = r3;
            return;
        L4:
            r3 = null;
            goto L5
        }

        static Object a(String r3) {
            Class r4 = f99331a;
            if (r4 != null) goto L8;
        L6:
            return null;
        L8:
            return r4.getMethod(r3, null).invoke(null, null);
        }
    }

    private static final class RuntimeHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final RuntimeMXBean f99332a = null;

        static {
            f99332a = a(FactoryHolder.a("getRuntimeMXBean"));
        }

        private static final RuntimeMXBean a(Object r3) {
            if (r3 == null) goto L6;
            return new ReflectiveRuntimeMXBean(r3);
        L6:
            return new FakeRuntimeMXBean();
        }
    }

    private static final class ThreadHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ThreadMXBean f99333a = null;

        static {
            f99333a = b(FactoryHolder.a("getThreadMXBean"));
        }

        static /* synthetic */ ThreadMXBean a() {
            return f99333a;
        }

        private static final ThreadMXBean b(Object r3) {
            if (r3 == null) goto L6;
            return new ReflectiveThreadMXBean(r3);
        L6:
            return new FakeThreadMXBean();
        }
    }

    public static ThreadMXBean a() {
        return ThreadHolder.a();
    }
}
