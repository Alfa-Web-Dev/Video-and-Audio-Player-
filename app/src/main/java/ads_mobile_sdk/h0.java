package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sz0 f5895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5896d;

    public h0(boolean r3, sz0 r4, long r5, Continuation r6) {
        this.f5894b = r3;
        this.f5895c = r4;
        this.f5896d = r5;
        super(2, r6);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r7, Continuation r8) {
        return new h0(this.f5894b, this.f5895c, this.f5896d, r8);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        return ((h0) create((CoroutineScope) r3, (Continuation) r4)).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r6) {
        Object r3 = IntrinsicsKt.g();
        int r4 = this.f5893a;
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
        if (this.f5894b == false) goto L15;
        sz0 r7 = this.f5895c;
        long r5 = this.f5896d;
        this.f5893a = 1;
        if (r7.d(r5, this) != r3) goto L19;
    L17:
        return r3;
    L15:
        sz0 r8 = this.f5895c;
        long r9 = this.f5896d;
        this.f5893a = 2;
        if (r8.b(r9, this) != r3) goto L19;
        goto L17
    }
}
