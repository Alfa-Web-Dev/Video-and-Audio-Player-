package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public abstract class w50 {
    public static final v50 a(final CoroutineScope r3) {
        Intrinsics.h(r3, "scope");
        return new nn4(r3);
    }

    public static final CoroutineScope b(CoroutineScope r3) {
        Intrinsics.h(r3, "$scope");
        return r3;
    }
}
