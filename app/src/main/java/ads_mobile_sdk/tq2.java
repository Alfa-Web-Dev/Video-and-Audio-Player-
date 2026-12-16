package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class tq2 extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15581a;

    public tq2(String r3, Continuation r4) {
        this.f15581a = r3;
        super(1, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation r3) {
        return new tq2(this.f15581a, r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        String r4 = this.f15581a;
        new tq2(r4, (Continuation) r3);
        Unit r5 = Unit.f86163a;
        IntrinsicsKt.g();
        ResultKt.b(r5);
        return r4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        return this.f15581a;
    }
}
