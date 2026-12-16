package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3129o5 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rf f48859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f48860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3154p5 f48861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48862d;

    public C3129o5(C3154p5 r3, ContinuationImpl r4) {
        this.f48861c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48860b = r3;
        this.f48862d |= Integer.MIN_VALUE;
        return this.f48861c.a(null, this);
    }
}
