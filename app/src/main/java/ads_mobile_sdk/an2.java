package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class an2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bn2 f636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f637c;

    public an2(bn2 r3, Continuation r4) {
        this.f636b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f635a = r3;
        this.f637c |= Integer.MIN_VALUE;
        return this.f636b.u(this);
    }
}
