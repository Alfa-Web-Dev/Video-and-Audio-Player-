package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.util.ArrayMap;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f90315b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TypeAttributes f90316c = null;

    @SourceDebugExtension
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ Collection f(Companion r3) {
            return r3.e();
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        public int b(ConcurrentHashMap r3, String r4, Function1 r5) {
            Intrinsics.h(r3, "<this>");
            Intrinsics.h(r4, "key");
            Intrinsics.h(r5, "compute");
            Integer r6 = (Integer) r3.get(r4);
            if (r6 != null) goto L16;
            monitor-enter(r3);
            Integer r7 = (Integer) r3.get(r4);     // Catch: Throwable -> L8
            if (r7 != null) goto L10;
            Object r8 = r5.invoke(r4);     // Catch: Throwable -> L8
            r3.putIfAbsent(r4, Integer.valueOf(((Number) r8).intValue()));     // Catch: Throwable -> L8
            r7 = (Integer) r8;     // Catch: Throwable -> L8
        L10:
            Intrinsics.g(r7, "this[key] ?: compute(key…is.putIfAbsent(key, it) }");     // Catch: Throwable -> L8
            int r9 = r7.intValue();     // Catch: Throwable -> L8
            monitor-exit(r3);
            return r9;
        L8:
            th = move-exception;
            throw th;
        L16:
            return r6.intValue();
        }

        public final TypeAttributes g(List r3) {
            Intrinsics.h(r3, "attributes");
            if (r3.isEmpty() == false) goto L7;
            return h();
        L7:
            return new TypeAttributes(r3, null);
        }

        public final TypeAttributes h() {
            return TypeAttributes.g();
        }

        private Companion() {
        }
    }

    static {
        f90315b = new Companion(null);
        f90316c = new TypeAttributes(CollectionsKt.n());
    }

    public /* synthetic */ TypeAttributes(List r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public static final /* synthetic */ TypeAttributes g() {
        return f90316c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected TypeRegistry e() {
        return f90315b;
    }

    public final TypeAttributes h(TypeAttributes r6) {
        Intrinsics.h(r6, "other");
        if (isEmpty() == true) goto L5;
    L7:
        ArrayList r3 = new ArrayList();
        Iterator r4 = Companion.f(f90315b).iterator();
    L9:
        if (r4.hasNext() == false) goto L18;
        int r5 = ((Number) r4.next()).intValue();
        TypeAttribute r7 = (TypeAttribute) d().get(r5);
        TypeAttribute r8 = (TypeAttribute) r6.d().get(r5);
        if (r7 != null) goto L15;
        if (r8 == null) goto L14;
        TypeAttribute r9 = r8.a(r7);
    L16:
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.a(r3, r9);
        goto L9
    L14:
        r9 = null;
        goto L16
    L15:
        r9 = r7.a(r8);
        goto L16
    L18:
        return f90315b.g(r3);
    L5:
        if (r6.isEmpty() == false) goto L7;
        return this;
    }

    public final boolean i(TypeAttribute r3) {
        Intrinsics.h(r3, "attribute");
        int r4 = f90315b.d(r3.b());
        if (d().get(r4) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final TypeAttributes k(TypeAttributes r6) {
        Intrinsics.h(r6, "other");
        if (isEmpty() == true) goto L5;
    L7:
        ArrayList r3 = new ArrayList();
        Iterator r4 = Companion.f(f90315b).iterator();
    L9:
        if (r4.hasNext() == false) goto L18;
        int r5 = ((Number) r4.next()).intValue();
        TypeAttribute r7 = (TypeAttribute) d().get(r5);
        TypeAttribute r8 = (TypeAttribute) r6.d().get(r5);
        if (r7 != null) goto L15;
        if (r8 == null) goto L14;
        TypeAttribute r9 = r8.c(r7);
    L16:
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.a(r3, r9);
        goto L9
    L14:
        r9 = null;
        goto L16
    L15:
        r9 = r7.c(r8);
        goto L16
    L18:
        return f90315b.g(r3);
    L5:
        if (r6.isEmpty() == false) goto L7;
        return this;
    }

    public final TypeAttributes l(TypeAttribute r3) {
        Intrinsics.h(r3, "attribute");
        if (i(r3) == false) goto L6;
        return this;
    L6:
        if (isEmpty() == true) goto L8;
        List r4 = CollectionsKt.N0(CollectionsKt.j1(this), r3);
        return f90315b.g(r4);
    L8:
        return new TypeAttributes(r3);
    }

    public final TypeAttributes o(TypeAttribute r5) {
        Intrinsics.h(r5, "attribute");
        if (isEmpty() == true) goto L13;
        ArrayMap r3 = d();
        ArrayList r4 = new ArrayList();
        Iterator<T> r6 = r3.iterator();
    L7:
        if (r6.hasNext() == false) goto L12;
        Object r7 = r6.next();
        if (Intrinsics.c((TypeAttribute) r7, r5) == true) goto L7;
        r4.add(r7);
        goto L7
    L12:
        if (r4.size() == d().d()) goto L13;
        return f90315b.g(r4);
    L13:
        return this;
    }

    private TypeAttributes(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        TypeAttribute r5 = (TypeAttribute) r4.next();
        f(r5.b(), r5);
        goto L4
    }

    private TypeAttributes(TypeAttribute r3) {
        this(CollectionsKt.e(r3));
    }
}
