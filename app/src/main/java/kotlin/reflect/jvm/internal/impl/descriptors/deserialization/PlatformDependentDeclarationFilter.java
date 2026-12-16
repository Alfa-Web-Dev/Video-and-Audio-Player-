package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface PlatformDependentDeclarationFilter {

    public static final class All implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final All f87517a = null;

        static {
            f87517a = new All();
        }

        private All() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
        public boolean a(ClassDescriptor r3, SimpleFunctionDescriptor r4) {
            Intrinsics.h(r3, "classDescriptor");
            Intrinsics.h(r4, "functionDescriptor");
            return true;
        }
    }

    public static final class NoPlatformDependent implements PlatformDependentDeclarationFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NoPlatformDependent f87518a = null;

        static {
            f87518a = new NoPlatformDependent();
        }

        private NoPlatformDependent() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
        public boolean a(ClassDescriptor r3, SimpleFunctionDescriptor r4) {
            Intrinsics.h(r3, "classDescriptor");
            Intrinsics.h(r4, "functionDescriptor");
            return !r4.getAnnotations().O0(PlatformDependentDeclarationFilterKt.a());
        }
    }

    boolean a(ClassDescriptor r3, SimpleFunctionDescriptor r4);
}
