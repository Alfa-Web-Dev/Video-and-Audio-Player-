package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class r43 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s43 f13518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Unit f13519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s43 f13521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13522e;

    public r43(s43 r3, Continuation r4) {
        this.f13521d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13520c = r3;
        this.f13522e |= Integer.MIN_VALUE;
        return this.f13521d.a(null, this);
    }
}
