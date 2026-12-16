package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2977i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f48435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f48436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f48437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48438d;

    public AbstractC2977i2(String r3, String r4) {
        Intrinsics.h(r3, "eventType");
        this.f48435a = r3;
        this.f48436b = r4;
        this.f48437c = System.currentTimeMillis();
    }
}
