package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class he0 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6121a;

    public he0(CoroutineScope r3) {
        Intrinsics.h(r3, "uiScope");
        this.f6121a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        boolean r6 = Intrinsics.c(r4.get("custom_close"), "1");
        f34.a(this.f6121a, null, new ge0(r3, null, r6), 3);
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18730p;
    }
}
