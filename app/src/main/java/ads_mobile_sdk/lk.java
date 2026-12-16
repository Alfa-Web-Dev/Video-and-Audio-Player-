package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class lk extends SuspendLambda implements Function1 {
    public lk(Continuation r3) {
        super(1, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation r3) {
        return new lk(r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        new lk((Continuation) r3);
        Unit r4 = Unit.f86163a;
        IntrinsicsKt.g();
        ResultKt.b(r4);
        return r4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        return Unit.f86163a;
    }
}
