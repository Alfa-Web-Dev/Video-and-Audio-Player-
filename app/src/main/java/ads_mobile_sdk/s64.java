package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class s64 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t64 f14242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t64 f14244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14245d;

    public s64(t64 r3, Continuation r4) {
        this.f14244c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f14243b = r3;
        this.f14245d |= Integer.MIN_VALUE;
        return this.f14244c.a(null, this);
    }
}
