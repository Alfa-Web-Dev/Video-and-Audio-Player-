package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class Java16RecordComponentsLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Java16RecordComponentsLoader f87768a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cache f87769b;

    public static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f87770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f87771b;

        public Cache(Method r3, Method r4) {
            this.f87770a = r3;
            this.f87771b = r4;
        }

        public final Method a() {
            return this.f87771b;
        }

        public final Method b() {
            return this.f87770a;
        }
    }

    static {
        f87768a = new Java16RecordComponentsLoader();
    }

    private Java16RecordComponentsLoader() {
    }

    private final Cache a(Object r5) {
        Class<?> r6 = r5.getClass();
        return new Cache(r6.getMethod("getType", null), r6.getMethod("getAccessor", null));
    L6:
        return new Cache(null, null);
    }

    private final Cache b(Object r3) {
        Cache r4 = f87769b;
        if (r4 != null) goto L6;
        Cache r5 = a(r3);
        f87769b = r5;
        return r5;
    L6:
        return r4;
    }

    public final Method c(Object r3) {
        Intrinsics.h(r3, "recordComponent");
        Method r4 = b(r3).a();
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.invoke(r3, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) r5;
    }

    public final Class d(Object r3) {
        Intrinsics.h(r3, "recordComponent");
        Method r4 = b(r3).b();
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.invoke(r3, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) r5;
    }
}
