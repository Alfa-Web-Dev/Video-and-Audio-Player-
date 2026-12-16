package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
public final class KotlinClassFinderKt {
    public static final KotlinJvmBinaryClass a(KotlinClassFinder r3, JavaClass r4, JvmMetadataVersion r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "javaClass");
        Intrinsics.h(r5, "jvmMetadataVersion");
        KotlinClassFinder.Result r6 = r3.b(r4, r5);
        if (r6 != null) goto L5;
        return null;
    L5:
        return r6.a();
    }

    public static final KotlinJvmBinaryClass b(KotlinClassFinder r3, ClassId r4, JvmMetadataVersion r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "classId");
        Intrinsics.h(r5, "jvmMetadataVersion");
        KotlinClassFinder.Result r6 = r3.a(r4, r5);
        if (r6 != null) goto L5;
        return null;
    L5:
        return r6.a();
    }
}
