package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3311vd extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3336wd f49474c;

    public C3311vd(C3336wd r3, Continuation r4) {
        this.f49474c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f49472a = r3;
        this.f49473b |= Integer.MIN_VALUE;
        return this.f49474c.emit(null, this);
    }
}
