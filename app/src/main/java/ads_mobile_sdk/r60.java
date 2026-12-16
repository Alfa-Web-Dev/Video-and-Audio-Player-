package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class r60 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s60 f13538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13539c;

    public r60(s60 r3, Continuation r4) {
        this.f13538b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f13537a = r3;
        this.f13539c |= Integer.MIN_VALUE;
        return this.f13538b.a(null, this);
    }
}
