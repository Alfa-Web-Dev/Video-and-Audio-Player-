package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class qc1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rc1 f12967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12968c;

    public qc1(rc1 r3, Continuation r4) {
        this.f12967b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12966a = r3;
        this.f12968c |= Integer.MIN_VALUE;
        return this.f12967b.u(this);
    }
}
