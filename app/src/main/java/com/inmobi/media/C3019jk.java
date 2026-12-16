package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3019jk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yj f48534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fi f48535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3044kk f48536c;

    public C3019jk(Yj r4, List r5) {
        Intrinsics.h(r4, "telemetryConfigMetaData");
        Intrinsics.h(r5, "samplingEvents");
        this.f48534a = r4;
        double r3 = Math.random();
        this.f48535b = new Fi(r4, r3, r5);
        this.f48536c = new C3044kk(r4, r3);
    }
}
