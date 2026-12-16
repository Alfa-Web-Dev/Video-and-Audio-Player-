package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes.dex */
public final class nf extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Deferred f10782b;

    public nf(Deferred r3, Continuation r4) {
        this.f10782b = r3;
        super(1, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation r3) {
        return new nf(this.f10782b, r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Deferred r4 = this.f10782b;
        return new nf(r4, (Continuation) r3).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r4) {
        Object r3 = IntrinsicsKt.g();
        int r5 = this.f10781a;
        if (r5 == 0) goto L9;
        if (r5 != 1) goto L8;
        ResultKt.b(r4);
        return r4;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        ResultKt.b(r4);
        Deferred r6 = this.f10782b;
        this.f10781a = 1;
        Object r7 = r6.m(this);
        if (r7 != r3) goto L12;
        return r3;
    L12:
        return r7;
    }
}
