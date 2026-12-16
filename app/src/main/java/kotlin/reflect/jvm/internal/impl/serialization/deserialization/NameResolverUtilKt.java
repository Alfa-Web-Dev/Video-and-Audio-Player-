package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class NameResolverUtilKt {
    public static final ClassId a(NameResolver r3, int r4) {
        Intrinsics.h(r3, "<this>");
        ClassId r5 = ClassId.f(r3.a(r4), r3.b(r4));
        Intrinsics.g(r5, "fromString(getQualifiedC… isLocalClassName(index))");
        return r5;
    }

    public static final Name b(NameResolver r3, int r4) {
        Intrinsics.h(r3, "<this>");
        Name r5 = Name.h(r3.getString(r4));
        Intrinsics.g(r5, "guessByFirstCharacter(getString(index))");
        return r5;
    }
}
