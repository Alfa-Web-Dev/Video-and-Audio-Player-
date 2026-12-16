package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class z73 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Job f19726a;

    public z73(Job r3) {
        this.f19726a = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Throwable r4 = (Throwable) r3;
        Job.DefaultImpls.a(this.f19726a, null, 1, null);
        return Unit.f86163a;
    }
}
