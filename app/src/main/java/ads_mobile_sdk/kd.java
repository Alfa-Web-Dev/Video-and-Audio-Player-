package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.PrecisionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final md f8520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PrecisionType f8522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8523d;

    public kd(md r3, long r4, PrecisionType r5, String r6) {
        Intrinsics.h(r3, "type");
        Intrinsics.h(r5, "precisionType");
        Intrinsics.h(r6, "currencyCode");
        this.f8520a = r3;
        this.f8521b = r4;
        this.f8522c = r5;
        this.f8523d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof kd) == true) goto L8;
        return false;
    L8:
        kd r9 = (kd) r8;
        if (this.f8520a == r9.f8520a) goto L12;
        return false;
    L12:
        if (this.f8521b == r9.f8521b) goto L15;
        return false;
    L15:
        if (this.f8522c == r9.f8522c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f8523d, r9.f8523d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f8520a.hashCode() * 31;
        int r4 = (Long.hashCode(this.f8521b) + r3) * 31;
        int r5 = (this.f8522c.hashCode() + r4) * 31;
        return this.f8523d.hashCode() + r5;
    }

    public final String toString() {
        return "AdValueParcel(type=" + this.f8520a + ", valueMicros=" + this.f8521b + ", precisionType=" + this.f8522c + ", currencyCode=" + this.f8523d + ")";
    }
}
