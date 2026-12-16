package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public interface StorageManager {
    NotNullLazyValue a(Function0 r3, Object r4);

    NotNullLazyValue b(Function0 r3, Function1 r4, Function1 r5);

    MemoizedFunctionToNullable c(Function1 r3);

    CacheWithNotNullValues d();

    NotNullLazyValue e(Function0 r3);

    Object f(Function0 r3);

    NullableLazyValue g(Function0 r3);

    CacheWithNullableValues h();

    MemoizedFunctionToNotNull i(Function1 r3);
}
