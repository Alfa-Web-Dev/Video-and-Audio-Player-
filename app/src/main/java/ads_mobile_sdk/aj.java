package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class aj extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bj f521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f522d;

    public aj(bj r3, Continuation r4) {
        this.f521c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f520b = r3;
        this.f522d |= Integer.MIN_VALUE;
        return this.f521c.u(this);
    }
}
