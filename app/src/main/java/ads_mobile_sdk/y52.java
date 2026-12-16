package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class y52 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f18810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e62 f18811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18812c;

    public y52(e62 r3, Continuation r4) {
        this.f18811b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18810a = r3;
        this.f18812c |= Integer.MIN_VALUE;
        return this.f18811b.x(this);
    }
}
