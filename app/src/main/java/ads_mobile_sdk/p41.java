package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class p41 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f12076b;

    public p41(Function1 r3, Continuation r4) {
        this.f12076b = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new p41(this.f12076b, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        Function1 r6 = this.f12076b;
        return new p41(r6, (Continuation) r4).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r4) {
        Object r3 = IntrinsicsKt.g();
        int r5 = this.f12075a;
        if (r5 == 0) goto L9;
        if (r5 != 1) goto L8;
        ResultKt.b(r4);
        return r4;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        ResultKt.b(r4);
        Function1 r6 = this.f12076b;
        this.f12075a = 1;
        Object r7 = r6.invoke(this);
        if (r7 != r3) goto L12;
        return r3;
    L12:
        return r7;
    }
}
