package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nc1 implements u50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lo f10753a;

    public nc1(lo r3) {
        Intrinsics.h(r3, "appState");
        this.f10753a = r3;
    }

    @Override // ads_mobile_sdk.u50
    public final Object a(Map r3, Continuation r4) {
        String r5 = (String) r3.get("key");
        String r6 = (String) r3.get("value");
        if (r5 == null) goto L13;
        if (r5.length() == 0) goto L13;
        lo r7 = this.f10753a;
        r7.getClass();
        Object r8 = lo.a(r7, r5, r6, r4);
        if (r8 != IntrinsicsKt.g()) goto L11;
        return r8;
    L11:
        return Unit.f86163a;
    L13:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.Z;
    }
}
