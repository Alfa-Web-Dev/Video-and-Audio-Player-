package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class NonReportingOverrideStrategy extends OverridingStrategy {
    public NonReportingOverrideStrategy() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
    public void b(CallableMemberDescriptor r3, CallableMemberDescriptor r4) {
        Intrinsics.h(r3, "first");
        Intrinsics.h(r4, "second");
        e(r3, r4);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
    public void c(CallableMemberDescriptor r3, CallableMemberDescriptor r4) {
        Intrinsics.h(r3, "fromSuper");
        Intrinsics.h(r4, "fromCurrent");
        e(r3, r4);
    }

    protected abstract void e(CallableMemberDescriptor r3, CallableMemberDescriptor r4);
}
