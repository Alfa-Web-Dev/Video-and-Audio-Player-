package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class g60 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h60 f5374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5375c;

    public g60(h60 r3, Continuation r4) {
        this.f5374b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f5373a = r3;
        this.f5375c |= Integer.MIN_VALUE;
        return this.f5374b.a(null, this);
    }
}
