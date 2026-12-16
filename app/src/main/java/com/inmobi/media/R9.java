package com.inmobi.media;

import com.inmobi.media.core.config.models.CrashConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class R9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gi f47350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Gi f47351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gi f47352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Gi f47353d;

    public R9(CrashConfig r4) {
        Intrinsics.h(r4, "config");
        this.f47350a = new Gi(r4.getCrashConfig().getSamplingPercent());
        this.f47351b = new Gi(r4.getCatchConfig().getSamplingPercent());
        this.f47352c = new Gi(r4.getANRConfig().getWatchdog().getSamplingPercent());
        this.f47353d = new Gi(r4.getANRConfig().getAppExitReason().getSamplingPercent());
    }
}
