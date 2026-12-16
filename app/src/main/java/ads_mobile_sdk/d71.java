package ads_mobile_sdk;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface d71 {
    Object a(d61 r3, Map r4, Continuation r5);

    default void a(String r3) {
        Intrinsics.h(r3, "adKey");
    }

    default d71 f() {
        return this;
    }

    y31 g();

    default boolean i() {
        return false;
    }

    default String k() {
        return null;
    }
}
