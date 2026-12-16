package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class eb4 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fb4 f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fb4 f3600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3601d;

    public eb4(fb4 r3, Continuation r4) {
        this.f3600c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f3599b = r3;
        this.f3601d |= Integer.MIN_VALUE;
        return this.f3600c.a(this);
    }
}
