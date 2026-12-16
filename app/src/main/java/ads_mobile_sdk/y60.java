package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class y60 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f18821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z60 f18822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18823c;

    public y60(z60 r3, Continuation r4) {
        this.f18822b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18821a = r3;
        this.f18823c |= Integer.MIN_VALUE;
        return this.f18822b.a(null, this);
    }
}
