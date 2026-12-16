package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CompositeAnnotations implements Annotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f87469a;

    public CompositeAnnotations(List r3) {
        Intrinsics.h(r3, "delegates");
        this.f87469a = r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean O0(FqName r3) {
        Intrinsics.h(r3, "fqName");
        Iterator r4 = CollectionsKt.c0(this.f87469a).iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (((Annotations) r4.next()).O0(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public AnnotationDescriptor b(final FqName r3) {
        Intrinsics.h(r3, "fqName");
        return (AnnotationDescriptor) SequencesKt.E(SequencesKt.M(CollectionsKt.c0(this.f87469a), new CompositeAnnotations$findAnnotation$1(r3)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List r3 = this.f87469a;
        if ((r3 instanceof Collection) == true) goto L5;
    L7:
        Iterator r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        if (((Annotations) r4.next()).isEmpty() == true) goto L9;
        return false;
    L14:
        return true;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt.F(CollectionsKt.c0(this.f87469a), AnonymousClass1.f87471i).iterator();
    }

    public CompositeAnnotations(Annotations... r3) {
        Intrinsics.h(r3, "delegates");
        this(ArraysKt.q1(r3));
    }
}
