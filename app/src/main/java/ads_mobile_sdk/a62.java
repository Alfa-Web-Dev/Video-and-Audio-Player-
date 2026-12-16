package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class a62 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e62 f170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f171d;

    public a62(e62 r3, Continuation r4) {
        this.f170c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f169b = r3;
        this.f171d |= Integer.MIN_VALUE;
        return this.f170c.b(null, this);
    }
}
