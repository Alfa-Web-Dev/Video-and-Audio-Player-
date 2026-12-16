package com.inmobi.media;

import android.app.Activity;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes5.dex */
public final class Nf extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f47149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f47150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f47151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pf f47152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47153e;

    public Nf(Pf r3, ContinuationImpl r4) {
        this.f47152d = r3;
        super(r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object r3) {
        this.f47151c = r3;
        this.f47153e |= Integer.MIN_VALUE;
        return Pf.a(this.f47152d, null, this);
    }
}
