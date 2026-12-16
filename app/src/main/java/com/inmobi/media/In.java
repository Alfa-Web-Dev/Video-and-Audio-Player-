package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class In {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3403z5 f46786c;

    public In(AdConfig.VideoPlayerViewabilityConfig r3) {
        Intrinsics.h(r3, "viewableConfig");
        this.f46784a = r3.getMinPercentageVisible();
        this.f46785b = r3.getPollingInterval();
        this.f46786c = AbstractC2971hl.a(r3.getMinDimensions());
    }
}
