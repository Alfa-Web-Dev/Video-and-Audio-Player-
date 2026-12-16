package ads_mobile_sdk;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class e71 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ou1 f3498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f3499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f71 f3501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3502e;

    public e71(f71 r3, Continuation r4) {
        this.f3501d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f3500c = r3;
        this.f3502e |= Integer.MIN_VALUE;
        return this.f3501d.a(null, this);
    }
}
