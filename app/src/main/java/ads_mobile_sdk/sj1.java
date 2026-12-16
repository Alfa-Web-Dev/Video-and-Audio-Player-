package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class sj1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bi1 f14554a;

    public sj1(bi1 r3) {
        Intrinsics.h(r3, "inspectorManager");
        this.f14554a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("persistentData");
        if (r6 != null) goto L7;
        return Unit.f86163a;
    L7:
        if (StringsKt.w0(r6) == true) goto L14;
        bi1 r7 = this.f14554a;
        r7.getClass();
        Object r8 = bi1.b(r7, r6, r5);
        if (r8 != IntrinsicsKt.g()) goto L12;
        return r8;
    L12:
        return Unit.f86163a;
    L14:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.O;
    }
}
