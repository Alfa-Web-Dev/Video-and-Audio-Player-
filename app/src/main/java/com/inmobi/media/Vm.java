package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes5.dex */
public final class Vm implements Flow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MutableStateFlow f47625a;

    public Vm(MutableStateFlow r3) {
        this.f47625a = r3;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r3, Continuation r4) {
        Object r5 = this.f47625a.collect(new Um(r3), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }
}
