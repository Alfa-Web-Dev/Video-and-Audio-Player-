package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
public final class z32 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c42 f19648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f19649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c42 f19651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19652e;

    public z32(c42 r3, Continuation r4) {
        this.f19651d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f19650c = r3;
        this.f19652e |= Integer.MIN_VALUE;
        return this.f19651d.a(this);
    }
}
