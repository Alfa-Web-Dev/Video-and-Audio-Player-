package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes.dex */
public final class pm3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f12486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w42 f12487b;

    public pm3(CoroutineContext r3, w42 r4) {
        Intrinsics.h(r3, "uiContext");
        Intrinsics.h(r4, "nativeAdCore");
        this.f12486a = r3;
        this.f12487b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        d61 r6 = (d61) this.f12487b.f17376e.get();
        if (r6 == null) goto L8;
        Object r7 = BuildersKt.g(this.f12486a, new om3(r6, null), r5);
        if (r7 != IntrinsicsKt.g()) goto L8;
        return r7;
    L8:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.Y;
    }
}
