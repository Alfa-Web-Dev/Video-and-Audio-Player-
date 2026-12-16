package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class id2 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wc2 f6983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6984d;

    public id2(boolean r3, wc2 r4, long r5, Continuation r6) {
        this.f6982b = r3;
        this.f6983c = r4;
        this.f6984d = r5;
        super(2, r6);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r7, Continuation r8) {
        return new id2(this.f6982b, this.f6983c, this.f6984d, r8);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        return ((id2) create((CoroutineScope) r3, (Continuation) r4)).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r6) {
        Object r3 = IntrinsicsKt.g();
        int r4 = this.f6981a;
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L9;
        if (r4 == 2) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        ResultKt.b(r6);
    L19:
        return Unit.f86163a;
    L10:
        ResultKt.b(r6);
        if (this.f6982b == false) goto L15;
        wc2 r7 = this.f6983c;
        long r5 = this.f6984d;
        this.f6981a = 1;
        if (r7.a(r5, this) != r3) goto L19;
    L17:
        return r3;
    L15:
        wc2 r8 = this.f6983c;
        long r9 = this.f6984d;
        this.f6981a = 2;
        if (r8.c(r9, this) != r3) goto L19;
        goto L17
    }
}
