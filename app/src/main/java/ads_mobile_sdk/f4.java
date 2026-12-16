package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f4249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4250c;

    public f4(g4 r3, Continuation r4) {
        this.f4249b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f4248a = r3;
        this.f4250c |= Integer.MIN_VALUE;
        return this.f4249b.w(this);
    }
}
