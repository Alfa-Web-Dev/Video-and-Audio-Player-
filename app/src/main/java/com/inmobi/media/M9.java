package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class M9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N9 f47061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47062c;

    public M9(N9 r3, ContinuationImpl r4) {
        this.f47061b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47060a = r3;
        this.f47062c |= Integer.MIN_VALUE;
        return this.f47061b.b(0, this);
    }
}
