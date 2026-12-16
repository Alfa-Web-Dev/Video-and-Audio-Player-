package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class jr2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kr2 f8076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kr2 f8078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8079d;

    public jr2(kr2 r3, Continuation r4) {
        this.f8078c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f8077b = r3;
        this.f8079d |= Integer.MIN_VALUE;
        return this.f8078c.u(this);
    }
}
