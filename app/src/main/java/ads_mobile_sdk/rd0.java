package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class rd0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vd0 f13633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13634c;

    public rd0(vd0 r3, Continuation r4) {
        this.f13633b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13632a = r3;
        this.f13634c |= Integer.MIN_VALUE;
        return this.f13633b.a(this);
    }
}
