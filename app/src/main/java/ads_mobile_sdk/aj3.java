package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class aj3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cj3 f547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f548c;

    public aj3(cj3 r3, Continuation r4) {
        this.f547b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f546a = r3;
        this.f548c |= Integer.MIN_VALUE;
        return cj3.b(this.f547b, null, this);
    }
}
