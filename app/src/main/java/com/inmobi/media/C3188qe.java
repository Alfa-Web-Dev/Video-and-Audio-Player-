package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3188qe extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f49088a;

    public C3188qe(Continuation r3) {
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        C3188qe r5 = new C3188qe(r4);
        r5.f49088a = ((Boolean) r3).booleanValue();
        return r5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        Boolean r5 = (Boolean) r3;
        r5.getClass();
        C3188qe r6 = new C3188qe((Continuation) r4);
        r6.f49088a = r5.booleanValue();
        return r6.invokeSuspend(Unit.f86163a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        IntrinsicsKt.g();
        ResultKt.b(r3);
        return Boxing.a(this.f49088a);
    }
}
