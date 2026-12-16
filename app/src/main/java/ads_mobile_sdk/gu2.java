package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class gu2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hu2 f5802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5803c;

    public gu2(hu2 r3, Continuation r4) {
        this.f5802b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f5801a = r3;
        this.f5803c |= Integer.MIN_VALUE;
        return this.f5802b.a(null, this);
    }
}
