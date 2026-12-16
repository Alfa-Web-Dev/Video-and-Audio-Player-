package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Xn extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Yn f47718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47719c;

    public Xn(Yn r3, ContinuationImpl r4) {
        this.f47718b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47717a = r3;
        this.f47719c |= Integer.MIN_VALUE;
        return this.f47718b.a(this);
    }
}
