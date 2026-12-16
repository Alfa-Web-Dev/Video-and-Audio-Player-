package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class e54 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f54 f3472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3473c;

    public e54(f54 r3, Continuation r4) {
        this.f3472b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f3471a = r3;
        this.f3473c |= Integer.MIN_VALUE;
        return this.f3472b.a(null, this);
    }
}
