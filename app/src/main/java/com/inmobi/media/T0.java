package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class T0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U0 f47454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47455c;

    public T0(U0 r3, ContinuationImpl r4) {
        this.f47454b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47453a = r3;
        this.f47455c |= Integer.MIN_VALUE;
        return this.f47454b.a(null, this);
    }
}
