package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KotlinType implements Annotated, KotlinTypeMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f90270a;

    public /* synthetic */ KotlinType(DefaultConstructorMarker r3) {
        this();
    }

    private final int E0() {
        if (KotlinTypeKt.a(this) == false) goto L7;
        return super.hashCode();
    L7:
        return (((H0().hashCode() * 31) + F0().hashCode()) * 31) + (I0() ? 1 : 0);
    }

    public abstract List F0();

    public abstract TypeAttributes G0();

    public abstract TypeConstructor H0();

    public abstract boolean I0();

    public abstract KotlinType J0(KotlinTypeRefiner r3);

    public abstract UnwrappedType K0();

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KotlinType) == true) goto L8;
        return false;
    L8:
        KotlinType r6 = (KotlinType) r5;
        if (I0() == r6.I0()) goto L11;
    L13:
        return false;
    L11:
        if (StrictEqualityTypeChecker.f90409a.a(K0(), r6.K0()) == false) goto L13;
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return AnnotationsTypeAttributeKt.a(G0());
    }

    public final int hashCode() {
        int r3 = this.f90270a;
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = E0();
        this.f90270a = r4;
        return r4;
    }

    public abstract MemberScope o();

    private KotlinType() {
    }
}
