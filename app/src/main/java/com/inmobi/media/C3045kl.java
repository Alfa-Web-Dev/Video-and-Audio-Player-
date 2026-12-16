package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3045kl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f48606d;

    public C3045kl(String r3, String r4, int r5, ArrayList r6) {
        Intrinsics.h(r3, "universalAdId");
        Intrinsics.h(r4, "adServingId");
        Intrinsics.h(r6, "trackers");
        this.f48603a = r3;
        this.f48604b = r4;
        this.f48605c = r5;
        this.f48606d = r6;
    }
}
