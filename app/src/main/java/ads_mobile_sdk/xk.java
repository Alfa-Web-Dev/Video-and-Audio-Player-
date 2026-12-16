package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xk implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y3 f18400a;

    public xk(y3 r3) {
        Intrinsics.h(r3, "adEventEmitter");
        this.f18400a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("name");
        if (r6 != null) goto L6;
        j21.c("App event with no name parameter.", null);
        return Unit.f86163a;
    L6:
        Unit r7 = this.f18400a.a(r6, (String) r4.get("info"), r5);
        if (r7 != IntrinsicsKt.g()) goto L10;
        return r7;
    L10:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18728n;
    }
}
