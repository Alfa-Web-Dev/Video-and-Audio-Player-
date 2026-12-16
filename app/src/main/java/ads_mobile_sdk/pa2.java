package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class pa2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qa2 f12217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12218c;

    public pa2(qa2 r3, Continuation r4) {
        this.f12217b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12216a = r3;
        this.f12218c |= Integer.MIN_VALUE;
        return this.f12217b.a(null, this);
    }
}
