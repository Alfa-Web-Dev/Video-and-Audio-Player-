package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3115ng extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3140og f48808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48809c;

    public C3115ng(C3140og r3, ContinuationImpl r4) {
        this.f48808b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r7) {
        this.f48807a = r7;
        this.f48809c |= Integer.MIN_VALUE;
        return this.f48808b.a(null, null, 0, this);
    }
}
