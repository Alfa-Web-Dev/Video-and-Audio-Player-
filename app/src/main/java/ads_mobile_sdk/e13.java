package ads_mobile_sdk;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class e13 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Job f3358a;

    public e13(Job r3) {
        this.f3358a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r3, Continuation r4) {
        Unit r5 = (Unit) r3;
        this.f3358a.cancel(new n33(new CancellationException("Ad request cancelled by publisher action.")));
        return Unit.f86163a;
    }
}
