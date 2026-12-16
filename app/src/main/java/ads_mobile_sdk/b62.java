package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class b62 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e62 f952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f953c;

    public b62(e62 r3, Continuation r4) {
        this.f952b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f951a = r3;
        this.f953c |= Integer.MIN_VALUE;
        return this.f952b.w(this);
    }
}
