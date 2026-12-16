package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3305v7 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3330w7 f49445c;

    public C3305v7(C3330w7 r3, Continuation r4) {
        this.f49445c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f49443a = r3;
        this.f49444b |= Integer.MIN_VALUE;
        return this.f49445c.emit(null, this);
    }
}
