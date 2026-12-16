package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectAnnotationSource implements SourceElement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation f87752b;

    public ReflectAnnotationSource(Annotation r3) {
        Intrinsics.h(r3, "annotation");
        this.f87752b = r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    public SourceFile b() {
        SourceFile r3 = SourceFile.f87421a;
        Intrinsics.g(r3, "NO_SOURCE_FILE");
        return r3;
    }

    public final Annotation d() {
        return this.f87752b;
    }
}
