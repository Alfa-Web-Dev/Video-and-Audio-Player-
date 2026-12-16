package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class x51 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j83 f18123b;

    public x51(j83 r3, Continuation r4) {
        this.f18123b = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new x51(this.f18123b, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        j83 r6 = this.f18123b;
        return new x51(r6, (Continuation) r4).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r4) {
        Object r3 = IntrinsicsKt.g();
        int r5 = this.f18122a;
        if (r5 == 0) goto L8;
        if (r5 != 1) goto L7;
        ResultKt.b(r4);
    L14:
        return Unit.f86163a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.b(r4);
        j83 r6 = this.f18123b;
        if (r6 == null) goto L14;
        this.f18122a = 1;
        if (r6.b(this) != r3) goto L14;
        return r3;
    }
}
