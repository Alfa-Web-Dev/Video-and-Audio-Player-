package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeParameterResolver {

    public static final class EMPTY implements TypeParameterResolver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EMPTY f88122a = null;

        static {
            f88122a = new EMPTY();
        }

        private EMPTY() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver
        public TypeParameterDescriptor a(JavaTypeParameter r3) {
            Intrinsics.h(r3, "javaTypeParameter");
            return null;
        }
    }

    TypeParameterDescriptor a(JavaTypeParameter r3);
}
