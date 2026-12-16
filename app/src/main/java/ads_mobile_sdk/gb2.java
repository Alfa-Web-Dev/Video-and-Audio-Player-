package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class gb2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hb2 f5448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5449c;

    public gb2(hb2 r3, Continuation r4) {
        this.f5448b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f5447a = r3;
        this.f5449c |= Integer.MIN_VALUE;
        return this.f5448b.a(null, this);
    }
}
