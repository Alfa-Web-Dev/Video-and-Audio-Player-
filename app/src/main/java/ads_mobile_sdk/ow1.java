package ads_mobile_sdk;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ow1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hq2 f11917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11919d;

    public ow1(String r3, hq2 r4, boolean r5, long r6) {
        Intrinsics.h(r3, "ad");
        Intrinsics.h(r4, BidResponsed.KEY_TOKEN);
        this.f11916a = r3;
        this.f11917b = r4;
        this.f11918c = r5;
        this.f11919d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ow1) == true) goto L8;
        return false;
    L8:
        ow1 r9 = (ow1) r8;
        if (Intrinsics.c(this.f11916a, r9.f11916a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f11917b, r9.f11917b) == true) goto L15;
        return false;
    L15:
        if (this.f11918c == r9.f11918c) goto L18;
        return false;
    L18:
        if (this.f11919d == r9.f11919d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int r3 = this.f11916a.hashCode() * 31;
        int r4 = (this.f11917b.hashCode() + r3) * 31;
        boolean r5 = this.f11918c;
        ?? r6 = r5;
        if (r5 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r4 + r6) * 31;
        return Long.hashCode(this.f11919d) + r7;
    }

    public final String toString() {
        return "LoadedAd(ad=" + this.f11916a + ", token=" + this.f11917b + ", isFromPreviousSession=" + this.f11918c + ", timeInCacheMs=" + this.f11919d + ")";
    }
}
