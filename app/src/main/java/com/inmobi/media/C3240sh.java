package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3240sh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3153p4 f49242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f49243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3265th f49244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49245d;

    public C3240sh(C3265th r3, Continuation r4) {
        this.f49244c = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f49243b = r3;
        this.f49245d |= Integer.MIN_VALUE;
        return this.f49244c.a(null, this);
    }
}
