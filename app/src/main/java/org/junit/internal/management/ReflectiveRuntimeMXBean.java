package org.junit.internal.management;

import java.lang.reflect.Method;
import org.junit.internal.Classes;

/* JADX INFO: loaded from: classes7.dex */
final class ReflectiveRuntimeMXBean implements RuntimeMXBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f99334a;

    private static final class Holder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Method f99335a = null;

        static {
            Method r3 = null;
            r3 = Classes.a("java.lang.management.RuntimeMXBean").getMethod("getInputArguments", null);     // Catch: Throwable -> L6
        L4:
            f99335a = r3;
        }
    }

    ReflectiveRuntimeMXBean(Object r3) {
        this.f99334a = r3;
    }
}
