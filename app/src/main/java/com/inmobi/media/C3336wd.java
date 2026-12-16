package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3336wd implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f49544a;

    public C3336wd(FlowCollector r3) {
        this.f49544a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof C3311vd) == false) goto L7;
        C3311vd r3 = (C3311vd) r6;
        int r4 = r3.f49473b;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f49473b = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f49472a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f49473b;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L20:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        FlowCollector r10 = this.f49544a;
        if ((((AbstractC2808bc) r5) instanceof Rl) == false) goto L20;
        r3.f49473b = 1;
        if (r10.emit(r5, r3) != r8) goto L20;
        return r8;
    L7:
        r3 = new C3311vd(this, r6);
        goto L8
    }
}
