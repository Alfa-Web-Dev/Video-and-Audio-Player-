package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3090mg extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3140og f48739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48740c;

    public C3090mg(C3140og r3, ContinuationImpl r4) {
        this.f48739b = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48738a = r3;
        this.f48740c |= Integer.MIN_VALUE;
        return this.f48739b.b(null, null, this);
    }
}
