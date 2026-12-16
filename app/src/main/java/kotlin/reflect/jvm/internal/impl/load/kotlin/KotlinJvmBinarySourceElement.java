package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

/* JADX INFO: loaded from: classes7.dex */
public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinJvmBinaryClass f88493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IncompatibleVersionErrorData f88494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f88495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DeserializedContainerAbiStability f88496e;

    public KotlinJvmBinarySourceElement(KotlinJvmBinaryClass r3, IncompatibleVersionErrorData r4, boolean r5, DeserializedContainerAbiStability r6) {
        Intrinsics.h(r3, "binaryClass");
        Intrinsics.h(r6, "abiStability");
        this.f88493b = r3;
        this.f88494c = r4;
        this.f88495d = r5;
        this.f88496e = r6;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
    public String a() {
        return "Class '" + this.f88493b.a().b().b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    public SourceFile b() {
        SourceFile r3 = SourceFile.f87421a;
        Intrinsics.g(r3, "NO_SOURCE_FILE");
        return r3;
    }

    public final KotlinJvmBinaryClass d() {
        return this.f88493b;
    }

    public String toString() {
        return KotlinJvmBinarySourceElement.class.getSimpleName() + ": " + this.f88493b;
    }
}
