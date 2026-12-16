package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitContextReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CallableDescriptor f89860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Name f89861d;

    public ContextReceiver(CallableDescriptor r3, KotlinType r4, Name r5, ReceiverValue r6) {
        Intrinsics.h(r3, "declarationDescriptor");
        Intrinsics.h(r4, "receiverType");
        super(r4, r6);
        this.f89860c = r3;
        this.f89861d = r5;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver
    public Name a() {
        return this.f89861d;
    }

    public CallableDescriptor d() {
        return this.f89860c;
    }

    public String toString() {
        return "Cxt { " + d() + " }";
    }
}
