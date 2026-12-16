package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicType extends FlexibleType implements DynamicTypeMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeAttributes f90249d;

    public DynamicType(KotlinBuiltIns r3, TypeAttributes r4) {
        Intrinsics.h(r3, "builtIns");
        Intrinsics.h(r4, "attributes");
        SimpleType r5 = r3.H();
        Intrinsics.g(r5, "builtIns.nothingType");
        SimpleType r6 = r3.I();
        Intrinsics.g(r6, "builtIns.nullableAnyType");
        super(r5, r6);
        this.f90249d = r4;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes G0() {
        return this.f90249d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean I0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public /* bridge */ /* synthetic */ KotlinType J0(KotlinTypeRefiner r3) {
        return T0(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    public /* bridge */ /* synthetic */ UnwrappedType L0(boolean r3) {
        return S0(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    public /* bridge */ /* synthetic */ UnwrappedType M0(KotlinTypeRefiner r3) {
        return T0(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    public /* bridge */ /* synthetic */ UnwrappedType N0(TypeAttributes r3) {
        return U0(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public SimpleType O0() {
        return Q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    public String R0(DescriptorRenderer r3, DescriptorRendererOptions r4) {
        Intrinsics.h(r3, "renderer");
        Intrinsics.h(r4, "options");
        return "dynamic";
    }

    public DynamicType S0(boolean r3) {
        return this;
    }

    public DynamicType T0(KotlinTypeRefiner r3) {
        Intrinsics.h(r3, "kotlinTypeRefiner");
        return this;
    }

    public DynamicType U0(TypeAttributes r3) {
        Intrinsics.h(r3, "newAttributes");
        return new DynamicType(TypeUtilsKt.i(O0()), r3);
    }
}
