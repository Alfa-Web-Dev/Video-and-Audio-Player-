package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicTypesKt {
    public static final boolean a(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        return r3.K0() instanceof DynamicType;
    }
}
