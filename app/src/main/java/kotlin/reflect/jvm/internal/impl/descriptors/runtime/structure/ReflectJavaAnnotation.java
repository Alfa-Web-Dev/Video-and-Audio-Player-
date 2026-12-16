package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ReflectJavaAnnotation extends ReflectJavaElement implements JavaAnnotation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Annotation f87788a;

    public ReflectJavaAnnotation(Annotation r3) {
        Intrinsics.h(r3, "annotation");
        this.f87788a = r3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    public /* bridge */ /* synthetic */ JavaClass H() {
        return Q();
    }

    public final Annotation P() {
        return this.f87788a;
    }

    public ReflectJavaClass Q() {
        return new ReflectJavaClass(JvmClassMappingKt.b(JvmClassMappingKt.a(this.f87788a)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    public ClassId a() {
        return ReflectClassUtilKt.a(JvmClassMappingKt.b(JvmClassMappingKt.a(this.f87788a)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    public boolean c() {
        return false;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof ReflectJavaAnnotation) == true) goto L5;
        return false;
    L5:
        if (this.f87788a != ((ReflectJavaAnnotation) r3).f87788a) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f87788a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    public Collection k() {
        Method[] r3 = JvmClassMappingKt.b(JvmClassMappingKt.a(this.f87788a)).getDeclaredMethods();
        Intrinsics.g(r3, "annotation.annotationClass.java.declaredMethods");
        ArrayList r4 = new ArrayList(r3.length);
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        Method r7 = r3[r6];
        ReflectJavaAnnotationArgument.Factory r8 = ReflectJavaAnnotationArgument.f87789b;
        Object r9 = r7.invoke(this.f87788a, null);
        Intrinsics.g(r9, "method.invoke(annotation)");
        r4.add(r8.a(r9, Name.i(r7.getName())));
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }

    public String toString() {
        return ReflectJavaAnnotation.class.getName() + ": " + this.f87788a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    public boolean y() {
        return false;
    }
}
