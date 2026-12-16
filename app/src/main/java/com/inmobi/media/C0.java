package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class C0 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f46352a;

    public C0(Function0 r3, Continuation r4) {
        this.f46352a = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        return new C0(this.f46352a, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        CoroutineScope r5 = (CoroutineScope) r3;
        Function0 r6 = this.f46352a;
        return new C0(r6, (Continuation) r4).invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        this.f46352a.invoke();
        return Unit.f86163a;
    }
}
