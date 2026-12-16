package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class u60 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v60 f15854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15855c;

    public u60(v60 r3, Continuation r4) {
        this.f15854b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f15853a = r3;
        this.f15855c |= Integer.MIN_VALUE;
        return this.f15854b.a(null, this);
    }
}
