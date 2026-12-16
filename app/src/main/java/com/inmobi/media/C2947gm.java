package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2947gm extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2972hm f48366c;

    public C2947gm(C2972hm r3, Continuation r4) {
        this.f48366c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48364a = r3;
        this.f48365b |= Integer.MIN_VALUE;
        return this.f48366c.emit(null, this);
    }
}
