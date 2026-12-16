package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3296un {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f49404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3403z5 f49405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3403z5 f49406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Sg f49407e;

    public C3296un(boolean r3, boolean r4, C3403z5 r5, C3403z5 r6, Sg r7) {
        Intrinsics.h(r5, "iconMinDimension");
        Intrinsics.h(r6, "mediaMinDimension");
        Intrinsics.h(r7, "nativeViewData");
        this.f49403a = r3;
        this.f49404b = r4;
        this.f49405c = r5;
        this.f49406d = r6;
        this.f49407e = r7;
    }
}
