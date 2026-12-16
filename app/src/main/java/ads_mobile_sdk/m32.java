package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class m32 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n32 f9977c;

    public m32(n32 r3, Continuation r4) {
        this.f9977c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f9975a = r3;
        this.f9976b |= Integer.MIN_VALUE;
        return this.f9977c.emit(null, this);
    }
}
