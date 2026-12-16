package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeEnhancementInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f88398a;

    public TypeEnhancementInfo(Map r3) {
        Intrinsics.h(r3, "map");
        this.f88398a = r3;
    }

    public final Map a() {
        return this.f88398a;
    }
}
