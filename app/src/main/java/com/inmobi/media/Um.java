package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes5.dex */
public final class Um implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f47571a;

    public Um(FlowCollector r3) {
        this.f47571a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r5, Continuation r6) {
        if ((r6 instanceof Tm) == false) goto L7;
        Tm r3 = (Tm) r6;
        int r4 = r3.f47500b;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47500b = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f47499a;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f47500b;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r7);
    L22:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        FlowCollector r10 = this.f47571a;
        if (((Mn) r5) != Mn.f47091b) goto L17;
        boolean r11 = true;
    L18:
        Boolean r12 = Boxing.a(r11);
        r3.f47500b = 1;
        if (r10.emit(r12, r3) != r8) goto L22;
        return r8;
    L17:
        r11 = false;
    L7:
        r3 = new Tm(this, r6);
        goto L8
    }
}
