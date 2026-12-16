package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2972hm implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f48423a;

    public C2972hm(FlowCollector r3) {
        this.f48423a = r3;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r6, Continuation r7) {
        if ((r7 instanceof C2947gm) == false) goto L7;
        C2947gm r3 = (C2947gm) r7;
        int r4 = r3.f48365b;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f48365b = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f48364a;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f48365b;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        ResultKt.b(r8);
    L22:
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        FlowCollector r10 = this.f48423a;
        Rl r11 = (Rl) r6;
        if (Intrinsics.c(r11, C2997in.f48476a) == false) goto L17;
    L18:
        r3.f48365b = 1;
        if (r10.emit(r6, r3) != r5) goto L22;
        return r5;
    L17:
        if ((r11 instanceof Pl) == false) goto L22;
    L7:
        r3 = new C2947gm(this, r7);
        goto L8
    }
}
