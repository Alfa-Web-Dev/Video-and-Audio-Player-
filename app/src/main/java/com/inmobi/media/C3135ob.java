package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: renamed from: com.inmobi.media.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3135ob extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f48883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f48884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f48885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3160pb f48886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48887e;

    public C3135ob(C3160pb r3, ContinuationImpl r4) {
        this.f48886d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f48885c = r3;
        this.f48887e |= Integer.MIN_VALUE;
        return this.f48886d.a(null, this);
    }
}
