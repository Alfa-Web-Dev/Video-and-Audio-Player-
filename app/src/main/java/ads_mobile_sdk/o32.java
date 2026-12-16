package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class o32 implements Flow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Flow f11373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r32 f11374b;

    public o32(Flow r3, r32 r4) {
        this.f11373a = r3;
        this.f11374b = r4;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r4, Continuation r5) {
        Object r6 = this.f11373a.collect(new n32(r4, this.f11374b), r5);
        if (r6 != IntrinsicsKt.g()) goto L6;
        return r6;
    L6:
        return Unit.f86163a;
    }
}
