package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public class Y extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InMobiAdRequestStatus f47720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f47721b;

    public Y(InMobiAdRequestStatus r3, V r4) {
        Intrinsics.h(r3, "status");
        Intrinsics.h(r4, "adFetchError");
        super(r3.getMessage());
        this.f47720a = r3;
        this.f47721b = r4;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AdFetchFailureException(statusCode=" + this.f47720a.getStatusCode() + ", statusMessage=" + this.f47720a.getMessage() + ", adFetchError=" + this.f47721b + ")";
    }
}
