package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Tf extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uf f47471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47472c;

    public Tf(Uf r3, ContinuationImpl r4) {
        this.f47471b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47470a = r3;
        this.f47472c |= Integer.MIN_VALUE;
        return this.f47471b.b(this);
    }
}
