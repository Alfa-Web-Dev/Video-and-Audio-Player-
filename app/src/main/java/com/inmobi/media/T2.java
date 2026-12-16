package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class T2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W2 f47458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47459c;

    public T2(W2 r3, ContinuationImpl r4) {
        this.f47458b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47457a = r3;
        this.f47459c |= Integer.MIN_VALUE;
        return this.f47458b.a(0, 0, this);
    }
}
