package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class pl3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ql3 f12476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12477c;

    public pl3(ql3 r3, Continuation r4) {
        this.f12476b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12475a = r3;
        this.f12477c |= Integer.MIN_VALUE;
        return this.f12476b.u(this);
    }
}
