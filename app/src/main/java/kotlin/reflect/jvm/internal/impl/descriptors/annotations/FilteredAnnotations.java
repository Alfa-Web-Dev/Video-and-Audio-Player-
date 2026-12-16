package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FilteredAnnotations implements Annotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotations f87472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f87473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f87474c;

    public FilteredAnnotations(Annotations r3, boolean r4, Function1 r5) {
        Intrinsics.h(r3, "delegate");
        Intrinsics.h(r5, "fqNameFilter");
        this.f87472a = r3;
        this.f87473b = r4;
        this.f87474c = r5;
    }

    private final boolean a(AnnotationDescriptor r3) {
        FqName r4 = r3.d();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (((Boolean) this.f87474c.invoke(r4)).booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean O0(FqName r3) {
        Intrinsics.h(r3, "fqName");
        if (((Boolean) this.f87474c.invoke(r3)).booleanValue() == true) goto L5;
        return false;
    L5:
        return this.f87472a.O0(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public AnnotationDescriptor b(FqName r3) {
        Intrinsics.h(r3, "fqName");
        if (((Boolean) this.f87474c.invoke(r3)).booleanValue() == true) goto L5;
        return null;
    L5:
        return this.f87472a.b(r3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        Annotations r3 = this.f87472a;
        if ((r3 instanceof Collection) == true) goto L5;
    L7:
        Iterator<AnnotationDescriptor> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L6;
        if (a(r4.next()) == false) goto L9;
        boolean r5 = true;
    L14:
        if (this.f87473b == false) goto L18;
        if (r5 == true) goto L17;
        return true;
    L17:
        return false;
    L18:
        return r5;
    L6:
        r5 = false;
        goto L14
    L5:
        if (((Collection) r3).isEmpty() == false) goto L7;
        goto L6
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        Annotations r3 = this.f87472a;
        ArrayList r4 = new ArrayList();
        Iterator<AnnotationDescriptor> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        AnnotationDescriptor r6 = r5.next();
        if (a(r6) == false) goto L4;
        r4.add(r6);
        goto L4
    L9:
        return r4.iterator();
    }

    public FilteredAnnotations(Annotations r3, Function1 r4) {
        Intrinsics.h(r3, "delegate");
        Intrinsics.h(r4, "fqNameFilter");
        this(r3, false, r4);
    }
}
