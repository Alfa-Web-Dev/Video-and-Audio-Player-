package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class g74 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h74 f5394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5395c;

    public g74(h74 r3, Continuation r4) {
        this.f5394b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f5393a = r3;
        this.f5395c |= Integer.MIN_VALUE;
        return h74.a(this.f5394b, this);
    }
}
