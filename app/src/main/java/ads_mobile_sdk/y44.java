package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class y44 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f18799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z44 f18800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18801c;

    public y44(z44 r3, Continuation r4) {
        this.f18800b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18799a = r3;
        this.f18801c |= Integer.MIN_VALUE;
        return this.f18800b.a(null, this);
    }
}
