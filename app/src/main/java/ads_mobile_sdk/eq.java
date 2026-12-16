package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class eq implements o12 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j83 f4019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f4020b;

    public eq(j83 r3) {
        Intrinsics.h(r3, "refreshListener");
        this.f4019a = r3;
        this.f4020b = new AtomicBoolean(false);
    }

    @Override // ads_mobile_sdk.o12
    public final Object e(Continuation r4) {
        if (this.f4020b.compareAndSet(false, true) == false) goto L10;
        Object r5 = this.f4019a.b(r4);
        if (r5 != IntrinsicsKt.g()) goto L8;
        return r5;
    L8:
        return Unit.f86163a;
    L10:
        return Unit.f86163a;
    }
}
