package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class vm2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wm2 f16988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16989c;

    public vm2(wm2 r3, Continuation r4) {
        this.f16988b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f16987a = r3;
        this.f16989c |= Integer.MIN_VALUE;
        return this.f16988b.u(this);
    }
}
