package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2842ck extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2868dk f48107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48108c;

    public C2842ck(C2868dk r3, ContinuationImpl r4) {
        this.f48107b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48106a = r3;
        this.f48108c |= Integer.MIN_VALUE;
        return this.f48107b.b(0, this);
    }
}
