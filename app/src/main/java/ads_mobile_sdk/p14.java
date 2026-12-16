package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class p14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yt0 f12019e;

    public p14(int r3, Integer r4, long r5, long r6, yt0 r8) {
        Intrinsics.h(r8, "fillDefinition");
        this.f12015a = r3;
        this.f12016b = r4;
        this.f12017c = r5;
        this.f12018d = r6;
        this.f12019e = r8;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof p14) == true) goto L8;
        return false;
    L8:
        p14 r9 = (p14) r8;
        if (this.f12015a == r9.f12015a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f12016b, r9.f12016b) == true) goto L15;
        return false;
    L15:
        if (Duration.u(this.f12017c, r9.f12017c) == true) goto L18;
        return false;
    L18:
        if (Duration.u(this.f12018d, r9.f12018d) == true) goto L21;
        return false;
    L21:
        if (this.f12019e == r9.f12019e) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f12015a) * 31;
        Integer r4 = this.f12016b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r3 + r5) * 31;
        int r7 = (Duration.K(this.f12017c) + r6) * 31;
        int r8 = (Duration.K(this.f12018d) + r7) * 31;
        return this.f12019e.hashCode() + r8;
    L5:
        r5 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "ThrottleConfiguration(nofillsBeforeThrottle=" + this.f12015a + ", postThrottleNofillsBeforeThrottle=" + this.f12016b + ", nofillRetentionTime=" + Duration.b0(this.f12017c) + ", callbackDelay=" + Duration.b0(this.f12018d) + ", fillDefinition=" + this.f12019e + ")";
    }
}
