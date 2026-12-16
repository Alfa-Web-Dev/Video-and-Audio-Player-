package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class rs1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public us1 f13975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ us1 f13977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13978d;

    public rs1(us1 r3, Continuation r4) {
        this.f13977c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13976b = r3;
        this.f13978d |= Integer.MIN_VALUE;
        return this.f13977c.u(this);
    }
}
