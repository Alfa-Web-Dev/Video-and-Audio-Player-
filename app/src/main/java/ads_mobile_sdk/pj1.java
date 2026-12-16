package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class pj1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qj1 f12414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12415c;

    public pj1(qj1 r3, Continuation r4) {
        this.f12414b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12413a = r3;
        this.f12415c |= Integer.MIN_VALUE;
        return this.f12414b.u(this);
    }
}
