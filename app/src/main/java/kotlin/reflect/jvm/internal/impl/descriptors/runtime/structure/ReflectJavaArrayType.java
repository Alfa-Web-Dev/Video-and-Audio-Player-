package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f87793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReflectJavaType f87794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection f87795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f87796e;

    public ReflectJavaArrayType(Type r3) {
        Intrinsics.h(r3, "reflectType");
        this.f87793b = r3;
        Type r4 = P();
        if ((r4 instanceof GenericArrayType) == false) goto L6;
        ReflectJavaType.Factory r5 = ReflectJavaType.f87819a;
        Type r6 = ((GenericArrayType) r4).getGenericComponentType();
        Intrinsics.g(r6, "genericComponentType");
        ReflectJavaType r7 = r5.a(r6);
    L10:
        this.f87794c = r7;
        this.f87795d = CollectionsKt.n();
        return;
    L6:
        if ((r4 instanceof Class) == false) goto L13;
        Class r8 = (Class) r4;
        if (r8.isArray() == false) goto L13;
        ReflectJavaType.Factory r9 = ReflectJavaType.f87819a;
        Class<?> r10 = r8.getComponentType();
        Intrinsics.g(r10, "getComponentType()");
        r7 = r9.a(r10);
    L13:
        throw new IllegalArgumentException("Not an array type (" + P().getClass() + "): " + P());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    protected Type P() {
        return this.f87793b;
    }

    public ReflectJavaType Q() {
        return this.f87794c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f87795d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType
    public /* bridge */ /* synthetic */ JavaType n() {
        return Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public boolean w() {
        return this.f87796e;
    }
}
