package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class xs3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f18546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ys3 f18547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18548c;

    public xs3(ys3 r3, Continuation r4) {
        this.f18547b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18546a = r3;
        this.f18548c |= Integer.MIN_VALUE;
        return this.f18547b.a(null, this);
    }
}
