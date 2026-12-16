package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

/* JADX INFO: loaded from: classes7.dex */
public final class RuntimeErrorReporter implements ErrorReporter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RuntimeErrorReporter f87761b = null;

    static {
        f87761b = new RuntimeErrorReporter();
    }

    private RuntimeErrorReporter() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
    public void a(CallableMemberDescriptor r4) {
        Intrinsics.h(r4, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + r4);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter
    public void b(ClassDescriptor r4, List r5) {
        Intrinsics.h(r4, "descriptor");
        Intrinsics.h(r5, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + r4.getName() + ", unresolved classes " + r5);
    }
}
