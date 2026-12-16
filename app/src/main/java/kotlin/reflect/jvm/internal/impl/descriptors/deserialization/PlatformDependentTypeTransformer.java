package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public interface PlatformDependentTypeTransformer {

    public static final class None implements PlatformDependentTypeTransformer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final None f87520a = null;

        static {
            f87520a = new None();
        }

        private None() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer
        public SimpleType a(ClassId r3, SimpleType r4) {
            Intrinsics.h(r3, "classId");
            Intrinsics.h(r4, "computedType");
            return r4;
        }
    }

    SimpleType a(ClassId r3, SimpleType r4);
}
