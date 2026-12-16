package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3358xa extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f49618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SuspendLambda f49619c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3358xa(Function2 r3, Continuation r4) {
        this.f49619c = (SuspendLambda) r3;
        super(2, r4);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object r3, Continuation r4) {
        C3358xa r5 = new C3358xa(this.f49619c, r4);
        r5.f49618b = r3;
        return r5;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object r3, Object r4) {
        ?? r5 = this.f49619c;
        C3358xa r6 = new C3358xa(r5, (Continuation) r4);
        r6.f49618b = (CoroutineScope) r3;
        return r6.invokeSuspend(Unit.f86163a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r4) {
        Object r3 = IntrinsicsKt.g();
        int r5 = this.f49617a;
        if (r5 == 0) goto L8;
        if (r5 != 1) goto L7;
        ResultKt.b(r4);
    L12:
        return Unit.f86163a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.b(r4);
        CoroutineScope r6 = (CoroutineScope) this.f49618b;
        ?? r7 = this.f49619c;
        this.f49617a = 1;
        if (r7.invoke(r6, this) != r3) goto L12;
        return r3;
    }
}
