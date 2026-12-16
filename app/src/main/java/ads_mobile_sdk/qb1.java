package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class qb1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rb1 f12957c;

    public qb1(rb1 r3, Continuation r4) {
        this.f12957c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12955a = r3;
        this.f12956b |= Integer.MIN_VALUE;
        return this.f12957c.emit(null, this);
    }
}
