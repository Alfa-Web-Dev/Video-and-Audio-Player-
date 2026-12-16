package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class j4 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f7534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f7535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7536c;

    public j4(k4 r3, Continuation r4) {
        this.f7535b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f7534a = r3;
        this.f7536c |= Integer.MIN_VALUE;
        return this.f7535b.u(this);
    }
}
