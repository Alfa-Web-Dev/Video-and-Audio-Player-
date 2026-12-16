package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class PredefinedFunctionEnhancementInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeEnhancementInfo f88374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f88375b;

    public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo r3, List r4) {
        Intrinsics.h(r4, "parametersInfo");
        this.f88374a = r3;
        this.f88375b = r4;
    }

    public final List a() {
        return this.f88375b;
    }

    public final TypeEnhancementInfo b() {
        return this.f88374a;
    }
}
