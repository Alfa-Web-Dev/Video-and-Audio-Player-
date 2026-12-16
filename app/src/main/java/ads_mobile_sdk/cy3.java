package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class cy3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dy3 f2393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2394c;

    public cy3(dy3 r3, Continuation r4) {
        this.f2393b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f2392a = r3;
        this.f2394c |= Integer.MIN_VALUE;
        return this.f2393b.u(this);
    }
}
