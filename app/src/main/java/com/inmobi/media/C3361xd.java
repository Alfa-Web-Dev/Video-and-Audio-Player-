package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3361xd implements Flow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MutableSharedFlow f49624a;

    public C3361xd(MutableSharedFlow r3) {
        this.f49624a = r3;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector r3, Continuation r4) {
        Object r5 = this.f49624a.collect(new C3336wd(r3), r4);
        if (r5 != IntrinsicsKt.g()) goto L6;
        return r5;
    L6:
        return Unit.f86163a;
    }
}
