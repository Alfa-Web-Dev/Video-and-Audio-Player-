package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3074m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f48700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3150p1 f48701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2822c0 f48702c;

    public C3074m0(CoroutineScope r3, C3150p1 r4, C2822c0 r5) {
        Intrinsics.h(r3, "coroutineScope");
        Intrinsics.h(r4, "adManagerContext");
        Intrinsics.h(r5, "adLifecycleData");
        this.f48700a = r3;
        this.f48701b = r4;
        this.f48702c = r5;
    }
}
