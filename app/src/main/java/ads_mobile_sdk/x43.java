package ads_mobile_sdk;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class x43 implements gt0 {
    public x43() {
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return (MutableSharedFlow) ou2.c(SharedFlowKt.b(1, 0, BufferOverflow.f91256b, 2, null));
    }
}
