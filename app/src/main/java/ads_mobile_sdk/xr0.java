package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18540d;

    public xr0(String r3, long r4, String r5, int r6) {
        Intrinsics.h(r3, "packageName");
        Intrinsics.h(r5, "deviceModel");
        this.f18537a = r3;
        this.f18538b = r4;
        this.f18539c = r5;
        this.f18540d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof xr0) == true) goto L8;
        return false;
    L8:
        xr0 r9 = (xr0) r8;
        if (Intrinsics.c(this.f18537a, r9.f18537a) == true) goto L12;
        return false;
    L12:
        if (this.f18538b == r9.f18538b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f18539c, r9.f18539c) == true) goto L18;
        return false;
    L18:
        if (this.f18540d == r9.f18540d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f18537a.hashCode() * 31;
        int r4 = (Long.hashCode(this.f18538b) + r3) * 31;
        int r5 = bc.a(this.f18539c, r4, 31);
        return Integer.hashCode(this.f18540d) + r5;
    }

    public final String toString() {
        return "EnvironmentData(packageName=" + this.f18537a + ", versionCode=" + this.f18538b + ", deviceModel=" + this.f18539c + ", apiVersion=" + this.f18540d + ")";
    }
}
