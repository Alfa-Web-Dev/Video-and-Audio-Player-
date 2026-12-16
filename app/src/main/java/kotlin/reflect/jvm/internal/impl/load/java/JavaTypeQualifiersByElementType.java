package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeQualifiersByElementType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f87930a;

    public JavaTypeQualifiersByElementType(EnumMap r3) {
        Intrinsics.h(r3, "defaultQualifiers");
        this.f87930a = r3;
    }

    public final JavaDefaultQualifiers a(AnnotationQualifierApplicabilityType r3) {
        return (JavaDefaultQualifiers) this.f87930a.get(r3);
    }

    public final EnumMap b() {
        return this.f87930a;
    }
}
