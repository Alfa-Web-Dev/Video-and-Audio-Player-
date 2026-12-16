package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
public final class wp extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xp f17813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f17814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f17816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xp f17817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17818f;

    public wp(xp r3, Continuation r4) {
        this.f17817e = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f17816d = r3;
        this.f17818f |= Integer.MIN_VALUE;
        return this.f17817e.b(false, this);
    }
}
