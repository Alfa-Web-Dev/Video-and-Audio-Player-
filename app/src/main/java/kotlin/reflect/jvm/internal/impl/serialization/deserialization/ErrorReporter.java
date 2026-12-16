package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface ErrorReporter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ErrorReporter f89955a = null;

    static {
        f89955a = new AnonymousClass1();
    }

    void a(CallableMemberDescriptor r3);

    void b(ClassDescriptor r3, List r4);
}
