package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class Java16SealedRecordLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Java16SealedRecordLoader f87772a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Cache f87773b;

    public static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f87774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f87775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f87776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f87777d;

        public Cache(Method r3, Method r4, Method r5, Method r6) {
            this.f87774a = r3;
            this.f87775b = r4;
            this.f87776c = r5;
            this.f87777d = r6;
        }

        public final Method a() {
            return this.f87775b;
        }

        public final Method b() {
            return this.f87777d;
        }

        public final Method c() {
            return this.f87776c;
        }

        public final Method d() {
            return this.f87774a;
        }
    }

    static {
        f87772a = new Java16SealedRecordLoader();
    }

    private Java16SealedRecordLoader() {
    }

    private final Cache a() {
        return new Cache(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
    L6:
        return new Cache(null, null, null, null);
    }

    private final Cache b() {
        Cache r3 = f87773b;
        if (r3 != null) goto L6;
        Cache r4 = a();
        f87773b = r4;
        return r4;
    L6:
        return r3;
    }

    public final Class[] c(Class r3) {
        Intrinsics.h(r3, "clazz");
        Method r4 = b().a();
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.invoke(r3, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) r5;
    }

    public final Object[] d(Class r3) {
        Intrinsics.h(r3, "clazz");
        Method r4 = b().b();
        if (r4 != null) goto L6;
        return null;
    L6:
        return (Object[]) r4.invoke(r3, null);
    }

    public final Boolean e(Class r3) {
        Intrinsics.h(r3, "clazz");
        Method r4 = b().c();
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.invoke(r3, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) r5;
    }

    public final Boolean f(Class r3) {
        Intrinsics.h(r3, "clazz");
        Method r4 = b().d();
        if (r4 != null) goto L5;
        return null;
    L5:
        Object r5 = r4.invoke(r3, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) r5;
    }
}
