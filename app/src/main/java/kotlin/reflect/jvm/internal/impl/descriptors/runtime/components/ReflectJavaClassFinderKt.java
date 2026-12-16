package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectJavaClassFinderKt {
    public static final Class a(ClassLoader r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "fqName");
        return Class.forName(r4, false, r3);
    L5:
        return null;
    }
}
