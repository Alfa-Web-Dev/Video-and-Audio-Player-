package io.ktor.util.pipeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.util.pipeline.DebugPipelineContext", f = "DebugPipelineContext.kt", l = {80}, m = "proceedLoop")
final class DebugPipelineContext$proceedLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f84067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    /* synthetic */ Object f84068u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ DebugPipelineContext f84069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f84070w;

    DebugPipelineContext$proceedLoop$1(DebugPipelineContext r3, Continuation r4) {
        this.f84069v = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f84068u = r3;
        this.f84070w |= Integer.MIN_VALUE;
        return DebugPipelineContext.h(this.f84069v, this);
    }
}
