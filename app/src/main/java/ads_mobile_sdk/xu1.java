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
public final class xu1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f18585b;

    public xu1(Function1 r3, Continuation r4) {
        this.f18585b = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new xu1(this.f18585b, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        Function1 r6 = this.f18585b;
        return new xu1(r6, (Continuation) r4).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r4) {
        Object r3 = IntrinsicsKt.g();
        int r5 = this.f18584a;
        if (r5 == 0) goto L8;
        if (r5 != 1) goto L7;
        ResultKt.b(r4);
    L12:
        return Unit.f86163a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.b(r4);
        Function1 r6 = this.f18585b;
        this.f18584a = 1;
        if (r6.invoke(this) != r3) goto L12;
        return r3;
    }
}
