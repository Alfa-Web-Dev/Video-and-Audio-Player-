package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class mt2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nt2 f10467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10468c;

    public mt2(nt2 r3, Continuation r4) {
        this.f10467b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f10466a = r3;
        this.f10468c |= Integer.MIN_VALUE;
        return this.f10467b.a(null, this);
    }
}
