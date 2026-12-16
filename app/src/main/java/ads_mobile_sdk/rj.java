package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class rj extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sj f13777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13778c;

    public rj(sj r3, Continuation r4) {
        this.f13777b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13776a = r3;
        this.f13778c |= Integer.MIN_VALUE;
        return this.f13777b.a(this);
    }
}
