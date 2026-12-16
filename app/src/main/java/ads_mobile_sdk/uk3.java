package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class uk3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vk3 f16157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16158c;

    public uk3(vk3 r3, Continuation r4) {
        this.f16157b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f16156a = r3;
        this.f16158c |= Integer.MIN_VALUE;
        return this.f16157b.u(this);
    }
}
