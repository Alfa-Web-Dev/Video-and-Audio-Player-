package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;

/* JADX INFO: loaded from: classes7.dex */
final class CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1 extends Lambda implements Function1<DescriptorRendererOptions, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1 f90540i = null;

    static {
        f90540i = new CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1();
    }

    CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1() {
        super(1);
    }

    public final void a(DescriptorRendererOptions r3) {
        Intrinsics.h(r3, "$this$withOptions");
        r3.o(ClassifierNamePolicy.FULLY_QUALIFIED.f89554a);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((DescriptorRendererOptions) r3);
        return Unit.f86163a;
    }
}
