package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class p32 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q32 f12052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q32 f12054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12055d;

    public p32(q32 r3, Continuation r4) {
        this.f12054c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12053b = r3;
        this.f12055d |= Integer.MIN_VALUE;
        return this.f12054c.a(null, 0, this);
    }
}
