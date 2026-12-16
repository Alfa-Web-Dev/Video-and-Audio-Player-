package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class fa3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ga3 f4455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ga3 f4457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4458d;

    public fa3(ga3 r3, Continuation r4) {
        this.f4457c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f4456b = r3;
        this.f4458d |= Integer.MIN_VALUE;
        return this.f4457c.t(this);
    }
}
