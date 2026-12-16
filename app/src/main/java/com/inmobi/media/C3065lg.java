package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3065lg extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3140og f48683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48684c;

    public C3065lg(C3140og r3, ContinuationImpl r4) {
        this.f48683b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48682a = r3;
        this.f48684c |= Integer.MIN_VALUE;
        return this.f48683b.a(null, null, this);
    }
}
