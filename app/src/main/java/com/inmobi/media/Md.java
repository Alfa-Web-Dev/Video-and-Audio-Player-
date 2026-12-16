package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Md extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nd f47071c;

    public Md(Nd r3, Continuation r4) {
        this.f47071c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47069a = r3;
        this.f47070b |= Integer.MIN_VALUE;
        return this.f47071c.emit(null, this);
    }
}
