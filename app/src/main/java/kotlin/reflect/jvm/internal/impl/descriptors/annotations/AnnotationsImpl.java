package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationsImpl implements Annotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f87463a;

    public AnnotationsImpl(List r3) {
        Intrinsics.h(r3, "annotations");
        this.f87463a = r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean O0(FqName r3) {
        return Annotations.DefaultImpls.b(this, r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public AnnotationDescriptor b(FqName r3) {
        return Annotations.DefaultImpls.a(this, r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return this.f87463a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return this.f87463a.iterator();
    }

    public String toString() {
        return this.f87463a.toString();
    }
}
