package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class tt2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ut2 f15628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15629c;

    public tt2(ut2 r3, Continuation r4) {
        this.f15628b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f15627a = r3;
        this.f15629c |= Integer.MIN_VALUE;
        return this.f15628b.a(null, this);
    }
}
