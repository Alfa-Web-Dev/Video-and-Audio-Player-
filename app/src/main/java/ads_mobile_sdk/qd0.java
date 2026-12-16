package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class qd0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vd0 f12988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12989c;

    public qd0(vd0 r3, Continuation r4) {
        this.f12988b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12987a = r3;
        this.f12989c |= Integer.MIN_VALUE;
        return vd0.a(this.f12988b, this);
    }
}
