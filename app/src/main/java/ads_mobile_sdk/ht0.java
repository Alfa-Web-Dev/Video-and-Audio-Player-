package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class ht0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediationAdError f6579b;

    public ht0(long r3, MediationAdError r4) {
        Intrinsics.h(r4, "adError");
        this.f6578a = r3;
        this.f6579b = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ht0) == true) goto L8;
        return false;
    L8:
        ht0 r9 = (ht0) r8;
        if (Duration.u(this.f6578a, r9.f6578a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f6579b, r9.f6579b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Duration.K(this.f6578a) * 31;
        return this.f6579b.hashCode() + r3;
    }

    public final String toString() {
        return "FailedAdSourceResult(latency=" + Duration.b0(this.f6578a) + ", adError=" + this.f6579b + ")";
    }
}
