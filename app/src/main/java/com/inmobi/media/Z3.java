package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Z3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2774a4 f47796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47797c;

    public Z3(C2774a4 r3, ContinuationImpl r4) {
        this.f47796b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47795a = r3;
        this.f47797c |= Integer.MIN_VALUE;
        return this.f47796b.a(this);
    }
}
