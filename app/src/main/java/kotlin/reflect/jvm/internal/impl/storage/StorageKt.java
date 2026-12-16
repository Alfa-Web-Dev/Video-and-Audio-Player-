package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes7.dex */
public final class StorageKt {
    public static final Object a(NotNullLazyValue r3, Object r4, KProperty r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "p");
        return r3.invoke();
    }

    public static final Object b(NullableLazyValue r3, Object r4, KProperty r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "p");
        return r3.invoke();
    }
}
