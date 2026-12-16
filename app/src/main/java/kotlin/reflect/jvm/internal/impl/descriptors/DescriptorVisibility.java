package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DescriptorVisibility {
    protected DescriptorVisibility() {
    }

    public final Integer a(DescriptorVisibility r3) {
        Intrinsics.h(r3, "visibility");
        return b().a(r3.b());
    }

    public abstract Visibility b();

    public abstract String c();

    public final boolean d() {
        return b().c();
    }

    public abstract boolean e(ReceiverValue r3, DeclarationDescriptorWithVisibility r4, DeclarationDescriptor r5, boolean r6);

    public abstract DescriptorVisibility f();

    public final String toString() {
        return b().toString();
    }
}
