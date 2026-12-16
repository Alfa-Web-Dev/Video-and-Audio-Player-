package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class OverridingStrategy {
    public OverridingStrategy() {
    }

    public abstract void a(CallableMemberDescriptor r3);

    public abstract void b(CallableMemberDescriptor r3, CallableMemberDescriptor r4);

    public abstract void c(CallableMemberDescriptor r3, CallableMemberDescriptor r4);

    public void d(CallableMemberDescriptor r3, Collection r4) {
        Intrinsics.h(r3, "member");
        Intrinsics.h(r4, "overridden");
        r3.O(r4);
    }
}
