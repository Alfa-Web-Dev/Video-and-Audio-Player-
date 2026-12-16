package kotlin.reflect.jvm.internal.impl.types.extensions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TypeAttributeTranslators {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f90521a;

    public TypeAttributeTranslators(List r3) {
        Intrinsics.h(r3, "translators");
        this.f90521a = r3;
    }

    public final List a() {
        return this.f90521a;
    }
}
