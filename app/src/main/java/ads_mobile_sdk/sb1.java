package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class sb1 implements Flow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Flow f14341a;

    public sb1(Flow r3) {
        this.f14341a = r3;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r3, Continuation r4) {
        Object r5 = this.f14341a.collect(new rb1(r3), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }
}
