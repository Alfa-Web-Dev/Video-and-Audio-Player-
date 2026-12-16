package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2996im implements Flow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Flow f48475a;

    public C2996im(Flow r3) {
        this.f48475a = r3;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r3, Continuation r4) {
        Object r5 = this.f48475a.collect(new C2972hm(r3), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }
}
