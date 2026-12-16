package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class z92 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ aa2 f19760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19761c;

    public z92(aa2 r3, Continuation r4) {
        this.f19760b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f19759a = r3;
        this.f19761c |= Integer.MIN_VALUE;
        return this.f19760b.a(null, this);
    }
}
