package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public interface AdditionalClassPartsProvider {

    public static final class None implements AdditionalClassPartsProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final None f87516a = null;

        static {
            f87516a = new None();
        }

        private None() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        public Collection b(ClassDescriptor r3) {
            Intrinsics.h(r3, "classDescriptor");
            return CollectionsKt.n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        public Collection c(ClassDescriptor r3) {
            Intrinsics.h(r3, "classDescriptor");
            return CollectionsKt.n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        public Collection d(Name r3, ClassDescriptor r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "classDescriptor");
            return CollectionsKt.n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        public Collection e(ClassDescriptor r3) {
            Intrinsics.h(r3, "classDescriptor");
            return CollectionsKt.n();
        }
    }

    Collection b(ClassDescriptor r3);

    Collection c(ClassDescriptor r3);

    Collection d(Name r3, ClassDescriptor r4);

    Collection e(ClassDescriptor r3);
}
