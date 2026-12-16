package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.k9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3033k9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3058l9 f48568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f48569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3058l9 f48570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48571d;

    public C3033k9(C3058l9 r3, ContinuationImpl r4) {
        this.f48570c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48569b = r3;
        this.f48571d |= Integer.MIN_VALUE;
        return this.f48570c.a(this);
    }
}
