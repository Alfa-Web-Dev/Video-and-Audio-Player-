package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\",\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/KClass;", "", "d", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "getSuperclasses$annotations", "(Lkotlin/reflect/KClass;)V", "superclasses", "kotlin-reflection"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class KClasses {
    /* JADX WARN: Multi-variable type inference failed */
    private static final Iterable a(KType r8) {
        KClassifier r3 = r8.j();
        Function0 r4 = null;
        Object[] r5 = 0;
        if ((r3 instanceof KClass) == false) goto L5;
        KClass r6 = (KClass) r3;
    L6:
        if (r6 == null) goto L21;
        List r7 = r6.h();
        if (r8.k().isEmpty() == true) goto L10;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        TypeSubstitutor r9 = TypeSubstitutor.f(((KTypeImpl) r8).c());
        List r10 = r7;
        ArrayList r11 = new ArrayList(CollectionsKt.y(r10, 10));
        Iterator r12 = r10.iterator();
    L13:
        if (r12.hasNext() == false) goto L19;
        KType r13 = (KType) r12.next();
        Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        KotlinType r14 = r9.p(((KTypeImpl) r13).c(), Variance.f90370e);
        if (r14 == null) goto L18;
        Intrinsics.g(r14, "substitutor.substitute((…: $supertype ($current)\")");
        r11.add(new KTypeImpl(r14, r4, 2, r5 == true ? 1 : 0));
        goto L13
    L18:
        throw new KotlinReflectionInternalError("Type substitution failed: " + r13 + " (" + r8 + ')');
    L19:
        return r11;
    L10:
        return r7;
    L21:
        throw new KotlinReflectionInternalError("Supertype not a class: " + r8);
    L5:
        r6 = null;
        goto L6
    }

    static /* synthetic */ Iterable b(KType r3) {
        return a(r3);
    }

    static /* synthetic */ Iterable c(KProperty1 r3, KClass r4) {
        return e(r3, r4);
    }

    public static final List d(KClass r3) {
        Intrinsics.h(r3, "<this>");
        List r4 = r3.h();
        ArrayList r5 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        KClassifier r7 = ((KType) r6.next()).j();
        if ((r7 instanceof KClass) == false) goto L8;
        KClass r8 = (KClass) r7;
    L9:
        if (r8 == null) goto L4;
        r5.add(r8);
        goto L4
    L8:
        r8 = null;
        goto L9
    L11:
        return r5;
    }

    private static final Iterable e(KProperty1 r3, KClass r4) {
        Intrinsics.h(r3, "$tmp0");
        return (Iterable) r3.invoke(r4);
    }
}
