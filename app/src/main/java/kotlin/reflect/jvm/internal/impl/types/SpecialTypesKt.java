package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SpecialTypesKt {
    public static final AbbreviatedType a(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        UnwrappedType r4 = r3.K0();
        if ((r4 instanceof AbbreviatedType) == true) goto L5;
        return null;
    L5:
        return (AbbreviatedType) r4;
    }

    public static final SimpleType b(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        AbbreviatedType r4 = a(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.T0();
    }

    public static final boolean c(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        return r3.K0() instanceof DefinitelyNotNullType;
    }

    private static final IntersectionTypeConstructor d(IntersectionTypeConstructor r8) {
        Collection r3 = r8.h();
        ArrayList r4 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r5 = r3.iterator();
        boolean r6 = false;
    L3:
        KotlinType r7 = null;
        if (r5.hasNext() == false) goto L9;
        KotlinType r9 = (KotlinType) r5.next();
        if (TypeUtils.l(r9) == false) goto L8;
        r9 = f(r9.K0(), false, 1, null);
        r6 = true;
    L8:
        r4.add(r9);
        goto L3
    L9:
        if (r6 == true) goto L11;
        return null;
    L11:
        KotlinType r10 = r8.i();
        if (r10 == null) goto L18;
        if (TypeUtils.l(r10) == false) goto L16;
        r10 = f(r10.K0(), false, 1, null);
    L16:
        r7 = r10;
    L18:
        return new IntersectionTypeConstructor(r4).n(r7);
    }

    public static final UnwrappedType e(UnwrappedType r7, boolean r8) {
        Intrinsics.h(r7, "<this>");
        DefinitelyNotNullType r9 = DefinitelyNotNullType.Companion.c(DefinitelyNotNullType.f90241d, r7, r8, false, 4, null);
        if (r9 == null) goto L5;
        return r9;
    L5:
        SimpleType r10 = g(r7);
        if (r10 == null) goto L9;
        return r10;
    L9:
        return r7.L0(false);
    }

    public static /* synthetic */ UnwrappedType f(UnwrappedType r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return e(r3, r4);
    }

    private static final SimpleType g(KotlinType r3) {
        TypeConstructor r4 = r3.H0();
        if ((r4 instanceof IntersectionTypeConstructor) == false) goto L5;
        IntersectionTypeConstructor r5 = (IntersectionTypeConstructor) r4;
    L6:
        if (r5 != null) goto L8;
        return null;
    L8:
        IntersectionTypeConstructor r6 = d(r5);
        if (r6 != null) goto L12;
        return null;
    L12:
        return r6.g();
    L5:
        r5 = null;
        goto L6
    }

    public static final SimpleType h(SimpleType r7, boolean r8) {
        Intrinsics.h(r7, "<this>");
        DefinitelyNotNullType r9 = DefinitelyNotNullType.Companion.c(DefinitelyNotNullType.f90241d, r7, r8, false, 4, null);
        if (r9 == null) goto L5;
        return r9;
    L5:
        SimpleType r10 = g(r7);
        if (r10 == null) goto L8;
        return r10;
    L8:
        return r7.O0(false);
    }

    public static /* synthetic */ SimpleType i(SimpleType r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return h(r3, r4);
    }

    public static final SimpleType j(SimpleType r3, SimpleType r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "abbreviatedType");
        if (KotlinTypeKt.a(r3) == false) goto L6;
        return r3;
    L6:
        return new AbbreviatedType(r3, r4);
    }

    public static final NewCapturedType k(NewCapturedType r8) {
        Intrinsics.h(r8, "<this>");
        return new NewCapturedType(r8.Q0(), r8.R0(), r8.S0(), r8.G0(), r8.I0(), true);
    }
}
