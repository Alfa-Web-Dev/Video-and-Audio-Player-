package ads_mobile_sdk;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class pu1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f12615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu1 f12617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12618e;

    public pu1(qu1 r3, Continuation r4) {
        this.f12617d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f12616c = r3;
        this.f12618e |= Integer.MIN_VALUE;
        return this.f12617d.a(null, this);
    }
}
