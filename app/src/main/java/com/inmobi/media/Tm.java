package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Tm extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Um f47501c;

    public Tm(Um r3, Continuation r4) {
        this.f47501c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47499a = r3;
        this.f47500b |= Integer.MIN_VALUE;
        return this.f47501c.emit(null, this);
    }
}
