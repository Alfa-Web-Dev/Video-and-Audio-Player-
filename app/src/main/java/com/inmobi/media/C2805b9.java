package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.inmobi.media.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2805b9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f47956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f47957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2934g9 f47958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47959d;

    public C2805b9(C2934g9 r3, Continuation r4) {
        this.f47958c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47957b = r3;
        this.f47959d |= Integer.MIN_VALUE;
        return this.f47958c.a(null, this);
    }
}
