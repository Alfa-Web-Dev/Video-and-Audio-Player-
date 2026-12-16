package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class A4 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4 f46252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46253c;

    public A4(C4 r3, ContinuationImpl r4) {
        this.f46252b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f46251a = r3;
        this.f46253c |= Integer.MIN_VALUE;
        return this.f46252b.a(this);
    }
}
