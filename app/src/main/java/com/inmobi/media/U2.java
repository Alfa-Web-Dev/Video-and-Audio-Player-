package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class U2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W2 f47519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47520c;

    public U2(W2 r3, ContinuationImpl r4) {
        this.f47519b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47518a = r3;
        this.f47520c |= Integer.MIN_VALUE;
        return this.f47519b.a(this);
    }
}
