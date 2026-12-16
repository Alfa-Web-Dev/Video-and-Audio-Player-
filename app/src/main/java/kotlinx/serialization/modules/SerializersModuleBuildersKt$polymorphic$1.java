package kotlinx.serialization.modules;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
public final class SerializersModuleBuildersKt$polymorphic$1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SerializersModuleBuildersKt$polymorphic$1 f93404a = null;

    static {
        f93404a = new SerializersModuleBuildersKt$polymorphic$1();
    }

    public SerializersModuleBuildersKt$polymorphic$1() {
    }

    public final void a(PolymorphicModuleBuilder r3) {
        Intrinsics.h(r3, "<this>");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((PolymorphicModuleBuilder) r3);
        return Unit.f86163a;
    }
}
