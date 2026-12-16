package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class xu0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yu0 f18578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f18581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yu0 f18582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18583f;

    public xu0(yu0 r3, Continuation r4) {
        this.f18582e = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f18581d = r3;
        this.f18583f |= Integer.MIN_VALUE;
        return this.f18582e.u(this);
    }
}
