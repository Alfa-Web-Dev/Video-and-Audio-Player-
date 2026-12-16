package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes5.dex */
public final class Nm extends Vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableSharedFlow f47167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47168b;

    public Nm(MutableSharedFlow r3, long r4) {
        Intrinsics.h(r3, "mediaEventFlow");
        this.f47167a = r3;
        this.f47168b = r4;
    }
}
