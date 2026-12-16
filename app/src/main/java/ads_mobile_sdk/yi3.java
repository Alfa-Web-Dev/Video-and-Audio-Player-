package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class yi3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cj3 f19097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19098c;

    public yi3(cj3 r3, Continuation r4) {
        this.f19097b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f19096a = r3;
        this.f19098c |= Integer.MIN_VALUE;
        return cj3.a(this.f19097b, null, this);
    }
}
