package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public interface TypeSystemContext extends TypeSystemOptimizationContext {
    boolean A(TypeConstructorMarker r3);

    boolean A0(KotlinTypeMarker r3);

    boolean B(CapturedTypeMarker r3);

    SimpleTypeMarker B0(SimpleTypeMarker r3, CaptureStatus r4);

    boolean C(KotlinTypeMarker r3);

    DefinitelyNotNullTypeMarker C0(SimpleTypeMarker r3);

    TypeConstructorMarker D(KotlinTypeMarker r3);

    boolean D0(TypeConstructorMarker r3);

    boolean E(TypeConstructorMarker r3);

    DynamicTypeMarker E0(FlexibleTypeMarker r3);

    boolean F(KotlinTypeMarker r3);

    boolean F0(TypeConstructorMarker r3, TypeConstructorMarker r4);

    FlexibleTypeMarker G(KotlinTypeMarker r3);

    KotlinTypeMarker H(List r3);

    CaptureStatus I(CapturedTypeMarker r3);

    TypeArgumentMarker J(CapturedTypeConstructorMarker r3);

    KotlinTypeMarker K(CapturedTypeMarker r3);

    boolean L(TypeConstructorMarker r3);

    boolean M(TypeConstructorMarker r3);

    SimpleTypeMarker N(KotlinTypeMarker r3);

    TypeVariance O(TypeArgumentMarker r3);

    KotlinTypeMarker Q(TypeArgumentMarker r3);

    boolean S(CapturedTypeMarker r3);

    boolean T(TypeParameterMarker r3, TypeConstructorMarker r4);

    TypeArgumentListMarker U(SimpleTypeMarker r3);

    boolean V(KotlinTypeMarker r3);

    TypeParameterMarker W(TypeConstructorMarker r3, int r4);

    TypeParameterMarker X(TypeConstructorMarker r3);

    boolean Y(KotlinTypeMarker r3);

    TypeVariance Z(TypeParameterMarker r3);

    SimpleTypeMarker a(KotlinTypeMarker r3);

    int a0(TypeArgumentListMarker r3);

    CapturedTypeMarker b(SimpleTypeMarker r3);

    List b0(KotlinTypeMarker r3);

    boolean c(SimpleTypeMarker r3);

    SimpleTypeMarker d(FlexibleTypeMarker r3);

    TypeArgumentMarker d0(KotlinTypeMarker r3);

    TypeConstructorMarker e(SimpleTypeMarker r3);

    CapturedTypeConstructorMarker e0(CapturedTypeMarker r3);

    SimpleTypeMarker f(SimpleTypeMarker r3, boolean r4);

    TypeArgumentMarker f0(KotlinTypeMarker r3, int r4);

    SimpleTypeMarker g(FlexibleTypeMarker r3);

    boolean h0(KotlinTypeMarker r3);

    int i(KotlinTypeMarker r3);

    boolean i0(KotlinTypeMarker r3);

    TypeArgumentMarker j(TypeArgumentListMarker r3, int r4);

    TypeArgumentMarker j0(SimpleTypeMarker r3, int r4);

    boolean k0(SimpleTypeMarker r3);

    KotlinTypeMarker l(KotlinTypeMarker r3, boolean r4);

    int l0(TypeConstructorMarker r3);

    SimpleTypeMarker m(DefinitelyNotNullTypeMarker r3);

    boolean n(TypeArgumentMarker r3);

    SimpleTypeMarker n0(SimpleTypeMarker r3);

    SimpleTypeMarker o(KotlinTypeMarker r3);

    Collection o0(TypeConstructorMarker r3);

    boolean p(SimpleTypeMarker r3);

    Collection p0(SimpleTypeMarker r3);

    boolean q(KotlinTypeMarker r3);

    RawTypeMarker q0(FlexibleTypeMarker r3);

    boolean r(TypeConstructorMarker r3);

    boolean r0(KotlinTypeMarker r3);

    boolean s(SimpleTypeMarker r3);

    TypeCheckerState.SupertypesPolicy s0(SimpleTypeMarker r3);

    boolean t(TypeConstructorMarker r3);

    boolean t0(SimpleTypeMarker r3);

    boolean v(SimpleTypeMarker r3);

    KotlinTypeMarker v0(KotlinTypeMarker r3);

    boolean w(SimpleTypeMarker r3);

    List x(TypeParameterMarker r3);

    List x0(TypeConstructorMarker r3);

    boolean y0(KotlinTypeMarker r3);

    List z(SimpleTypeMarker r3, TypeConstructorMarker r4);

    TypeParameterMarker z0(TypeVariableTypeConstructorMarker r3);
}
