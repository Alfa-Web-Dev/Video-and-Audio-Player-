package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes5.dex */
public final class Ce implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f46379a;

    public Ce(CoroutineScope r3, Function1 r4) {
        this.f46379a = r4;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object r3, Continuation r4) {
        boolean r5 = ((Boolean) r3).booleanValue();
        this.f46379a.invoke(Boxing.a(r5));
        return Unit.f86163a;
    }
}
