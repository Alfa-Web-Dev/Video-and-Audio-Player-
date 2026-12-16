package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class le3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ me3 f9350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9351c;

    public le3(me3 r3, Continuation r4) {
        this.f9350b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f9349a = r3;
        this.f9351c |= Integer.MIN_VALUE;
        return this.f9350b.u(this);
    }
}
