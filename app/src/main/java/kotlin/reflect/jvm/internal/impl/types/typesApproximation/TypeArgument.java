package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

/* JADX INFO: loaded from: classes7.dex */
final class TypeArgument {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeParameterDescriptor f90541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinType f90542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinType f90543c;

    public TypeArgument(TypeParameterDescriptor r3, KotlinType r4, KotlinType r5) {
        Intrinsics.h(r3, "typeParameter");
        Intrinsics.h(r4, "inProjection");
        Intrinsics.h(r5, "outProjection");
        this.f90541a = r3;
        this.f90542b = r4;
        this.f90543c = r5;
    }

    public final KotlinType a() {
        return this.f90542b;
    }

    public final KotlinType b() {
        return this.f90543c;
    }

    public final TypeParameterDescriptor c() {
        return this.f90541a;
    }

    public final boolean d() {
        return KotlinTypeChecker.f90380a.d(this.f90542b, this.f90543c);
    }
}
