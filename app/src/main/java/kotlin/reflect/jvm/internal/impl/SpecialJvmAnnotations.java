package kotlin.reflect.jvm.internal.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SpecialJvmAnnotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecialJvmAnnotations f87072a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f87073b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ClassId f87074c = null;

    static {
        f87072a = new SpecialJvmAnnotations();
        List r3 = CollectionsKt.q(new FqName[]{JvmAnnotationNames.f87942a, JvmAnnotationNames.f87952k, JvmAnnotationNames.f87953l, JvmAnnotationNames.f87945d, JvmAnnotationNames.f87947f, JvmAnnotationNames.f87950i});
        LinkedHashSet r4 = new LinkedHashSet();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(ClassId.m((FqName) r5.next()));
        goto L4
    L6:
        f87073b = r4;
        ClassId r6 = ClassId.m(JvmAnnotationNames.f87951j);
        Intrinsics.g(r6, "topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION)");
        f87074c = r6;
    }

    private SpecialJvmAnnotations() {
    }

    public final ClassId a() {
        return f87074c;
    }

    public final Set b() {
        return f87073b;
    }

    public final boolean c(KotlinJvmBinaryClass r4) {
        Intrinsics.h(r4, "klass");
        final Ref.BooleanRef r3 = new Ref.BooleanRef();
        r4.d(new SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation$1(r3), null);
        return r3.f86623a;
    }
}
