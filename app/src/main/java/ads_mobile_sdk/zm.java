package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class zm extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f20125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ an f20126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20127c;

    public zm(an r3, Continuation r4) {
        this.f20126b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f20125a = r3;
        this.f20127c |= Integer.MIN_VALUE;
        return this.f20126b.u(this);
    }
}
