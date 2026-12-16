package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class y extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sz0 f18631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18632c;

    public y(sz0 r3, long r4, Continuation r5) {
        this.f18631b = r3;
        this.f18632c = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r4, Continuation r5) {
        return new y(this.f18631b, this.f18632c, r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r4, Object r5) {
        CoroutineScope r6 = (CoroutineScope) r4;
        sz0 r3 = this.f18631b;
        long r7 = this.f18632c;
        return new y(r3, r7, (Continuation) r5).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r6) {
        Object r3 = IntrinsicsKt.g();
        int r4 = this.f18630a;
        if (r4 == 0) goto L8;
        if (r4 != 1) goto L7;
        ResultKt.b(r6);
    L12:
        return Unit.f86163a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.b(r6);
        sz0 r7 = this.f18631b;
        long r5 = this.f18632c;
        this.f18630a = 1;
        if (r7.d(r5, this) != r3) goto L12;
        return r3;
    }
}
