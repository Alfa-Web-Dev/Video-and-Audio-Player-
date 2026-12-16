package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UnwrappedType extends KotlinType {
    public /* synthetic */ UnwrappedType(DefaultConstructorMarker r3) {
        this();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    public final UnwrappedType K0() {
        return this;
    }

    public abstract UnwrappedType L0(boolean r3);

    public abstract UnwrappedType M0(KotlinTypeRefiner r3);

    public abstract UnwrappedType N0(TypeAttributes r3);

    private UnwrappedType() {
        super(null);
    }
}
