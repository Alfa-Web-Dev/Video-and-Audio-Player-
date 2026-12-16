package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonObject f13543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonObject f13544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JsonObject f13545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JsonObject f13546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JsonObject f13547e;

    public r62(JsonObject r3, JsonObject r4, JsonObject r5, JsonObject r6, JsonObject r7) {
        Intrinsics.h(r3, "assetViewsSignal");
        Intrinsics.h(r4, "nativeAdViewSignal");
        Intrinsics.h(r5, "scrollViewSignal");
        Intrinsics.h(r6, "lockScreenSignal");
        Intrinsics.h(r7, "adScreenSignal");
        this.f13543a = r3;
        this.f13544b = r4;
        this.f13545c = r5;
        this.f13546d = r6;
        this.f13547e = r7;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof r62) == true) goto L8;
        return false;
    L8:
        r62 r6 = (r62) r5;
        if (Intrinsics.c(this.f13543a, r6.f13543a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f13544b, r6.f13544b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f13545c, r6.f13545c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f13546d, r6.f13546d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f13547e, r6.f13547e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f13543a.hashCode() * 31;
        int r4 = c2.a(this.f13544b, r3, 31);
        int r5 = c2.a(this.f13545c, r4, 31);
        int r6 = c2.a(this.f13546d, r5, 31);
        return this.f13547e.hashCode() + r6;
    }

    public final String toString() {
        return "NativeAdSignals(assetViewsSignal=" + this.f13543a + ", nativeAdViewSignal=" + this.f13544b + ", scrollViewSignal=" + this.f13545c + ", lockScreenSignal=" + this.f13546d + ", adScreenSignal=" + this.f13547e + ")";
    }
}
