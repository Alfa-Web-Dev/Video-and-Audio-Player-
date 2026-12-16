package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeRegistry<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f90617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f90618b;

    public TypeRegistry() {
        this.f90617a = new ConcurrentHashMap();
        this.f90618b = new AtomicInteger(0);
    }

    public static final /* synthetic */ AtomicInteger a(TypeRegistry r3) {
        return r3.f90618b;
    }

    public abstract int b(ConcurrentHashMap r3, String r4, Function1 r5);

    public final NullableArrayMapAccessor c(KClass r3) {
        Intrinsics.h(r3, "kClass");
        return new NullableArrayMapAccessor(r3, d(r3));
    }

    public final int d(KClass r3) {
        Intrinsics.h(r3, "kClass");
        ConcurrentHashMap r4 = this.f90617a;
        String r5 = r3.m();
        Intrinsics.e(r5);
        return b(r4, r5, new TypeRegistry$getId$1(this));
    }

    protected final Collection e() {
        Collection<V> r3 = this.f90617a.values();
        Intrinsics.g(r3, "idPerType.values");
        return r3;
    }
}
