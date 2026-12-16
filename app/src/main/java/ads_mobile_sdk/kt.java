package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class kt extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ot f8884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k84 f8885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ot f8887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8888e;

    public kt(ot r3, Continuation r4) {
        this.f8887d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f8886c = r3;
        this.f8888e |= Integer.MIN_VALUE;
        return ot.a(this.f8887d, null, this);
    }
}
