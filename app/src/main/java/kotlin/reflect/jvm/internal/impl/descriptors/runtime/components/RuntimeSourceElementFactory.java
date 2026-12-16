package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;

/* JADX INFO: loaded from: classes7.dex */
public final class RuntimeSourceElementFactory implements JavaSourceElementFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RuntimeSourceElementFactory f87765a = null;

    public static final class RuntimeSourceElement implements JavaSourceElement {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReflectJavaElement f87766b;

        public RuntimeSourceElement(ReflectJavaElement r3) {
            Intrinsics.h(r3, "javaElement");
            this.f87766b = r3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
        public SourceFile b() {
            SourceFile r3 = SourceFile.f87421a;
            Intrinsics.g(r3, "NO_SOURCE_FILE");
            return r3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement
        public /* bridge */ /* synthetic */ JavaElement c() {
            return d();
        }

        public ReflectJavaElement d() {
            return this.f87766b;
        }

        public String toString() {
            return RuntimeSourceElement.class.getName() + ": " + d();
        }
    }

    static {
        f87765a = new RuntimeSourceElementFactory();
    }

    private RuntimeSourceElementFactory() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory
    public JavaSourceElement a(JavaElement r3) {
        Intrinsics.h(r3, "javaElement");
        return new RuntimeSourceElement((ReflectJavaElement) r3);
    }
}
