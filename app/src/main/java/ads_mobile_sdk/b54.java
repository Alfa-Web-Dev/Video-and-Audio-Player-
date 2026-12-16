package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class b54 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c54 f938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f939c;

    public b54(c54 r3, Continuation r4) {
        this.f938b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f937a = r3;
        this.f939c |= Integer.MIN_VALUE;
        return this.f938b.a(null, this);
    }
}
