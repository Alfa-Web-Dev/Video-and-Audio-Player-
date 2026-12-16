package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaClassesTracker {

    public static final class Default implements JavaClassesTracker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Default f87902a = null;

        static {
            f87902a = new Default();
        }

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker
        public void a(JavaClassDescriptor r3) {
            Intrinsics.h(r3, "classDescriptor");
        }
    }

    void a(JavaClassDescriptor r3);
}
