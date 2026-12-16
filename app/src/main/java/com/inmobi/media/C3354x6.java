package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3354x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineScope f49611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableSharedFlow f49612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3108n9 f49613d;

    public C3354x6(Context r3, CoroutineScope r4, MutableSharedFlow r5, C3108n9 r6) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "coroutineScope");
        Intrinsics.h(r5, "mediaEventFlow");
        this.f49610a = r3;
        this.f49611b = r4;
        this.f49612c = r5;
        this.f49613d = r6;
    }
}
