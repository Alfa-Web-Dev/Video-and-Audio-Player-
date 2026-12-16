package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
public final class b42 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c42 f893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Mutex f895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c42 f897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f898f;

    public b42(c42 r3, Continuation r4) {
        this.f897e = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f896d = r3;
        this.f898f |= Integer.MIN_VALUE;
        return this.f897e.a(null, this);
    }
}
