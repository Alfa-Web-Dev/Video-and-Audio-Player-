package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class qt2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rt2 f13306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13307c;

    public qt2(rt2 r3, Continuation r4) {
        this.f13306b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13305a = r3;
        this.f13307c |= Integer.MIN_VALUE;
        return this.f13306b.a(null, this);
    }
}
