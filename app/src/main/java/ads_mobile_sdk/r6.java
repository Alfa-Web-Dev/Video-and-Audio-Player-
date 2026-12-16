package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdRequest f13536b;

    public r6(long r3, AdRequest r4) {
        this.f13535a = r3;
        this.f13536b = r4;
    }

    public final AdRequest a() {
        return this.f13536b;
    }

    public final long b() {
        return this.f13535a;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof r6) == true) goto L8;
        return false;
    L8:
        r6 r9 = (r6) r8;
        if (Duration.u(this.f13535a, r9.f13535a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f13536b, r9.f13536b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Duration.K(this.f13535a) * 31;
        AdRequest r4 = this.f13536b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "StoppedPreloadState(stopTime=" + Duration.b0(this.f13535a) + ", adRequest=" + this.f13536b + ")";
    }
}
