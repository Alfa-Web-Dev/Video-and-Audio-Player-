package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class z52 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e62 f19694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19695c;

    public z52(e62 r3, Continuation r4) {
        this.f19694b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f19693a = r3;
        this.f19695c |= Integer.MIN_VALUE;
        return this.f19694b.y(this);
    }
}
