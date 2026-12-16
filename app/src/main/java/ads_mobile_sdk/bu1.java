package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class bu1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cu1 f1537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1538c;

    public bu1(cu1 r3, Continuation r4) {
        this.f1537b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f1536a = r3;
        this.f1538c |= Integer.MIN_VALUE;
        return this.f1537b.a(null, this);
    }
}
