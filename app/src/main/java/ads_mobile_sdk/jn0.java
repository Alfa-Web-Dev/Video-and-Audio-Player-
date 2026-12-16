package ads_mobile_sdk;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes.dex */
public final class jn0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d61 f7970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f7971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Mutex f7972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f7973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kn0 f7974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7975g;

    public jn0(kn0 r3, Continuation r4) {
        this.f7974f = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f7973e = r3;
        this.f7975g |= Integer.MIN_VALUE;
        return this.f7974f.a(null, null, this);
    }
}
