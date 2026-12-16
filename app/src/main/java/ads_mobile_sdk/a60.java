package ads_mobile_sdk;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public abstract class a60 {
    public static final void a(CoroutineScope r4, x50 r5, Function2 r6) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "coroutineSequence");
        Intrinsics.h(r6, "block");
        BuildersKt.c(r4, EmptyCoroutineContext.f86389a, CoroutineStart.f91107d, new z50(r5, r6, null));
    }
}
