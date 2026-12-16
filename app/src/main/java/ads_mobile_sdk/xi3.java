package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class xi3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f18378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cj3 f18379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18380c;

    public xi3(cj3 r3, Continuation r4) {
        this.f18379b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18378a = r3;
        this.f18380c |= Integer.MIN_VALUE;
        return cj3.a(this.f18379b, this);
    }
}
