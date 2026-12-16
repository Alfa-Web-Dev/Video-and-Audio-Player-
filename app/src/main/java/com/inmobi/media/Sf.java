package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class Sf extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uf f47430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47431c;

    public Sf(Uf r3, ContinuationImpl r4) {
        this.f47430b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47429a = r3;
        this.f47431c |= Integer.MIN_VALUE;
        return this.f47430b.a(this);
    }
}
