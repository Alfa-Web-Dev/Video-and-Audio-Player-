package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesPlacement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class sm1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AdChoicesPlacement f14616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14617h;

    public sm1(String r3, List r4, int r5, int r6, int r7, long r8, AdChoicesPlacement r9, boolean r10) {
        Intrinsics.h(r3, "text");
        Intrinsics.h(r4, "icons");
        Intrinsics.h(r9, "attributionInfoPlacement");
        this.f14610a = r3;
        this.f14611b = r4;
        this.f14612c = r5;
        this.f14613d = r6;
        this.f14614e = r7;
        this.f14615f = r8;
        this.f14616g = r9;
        this.f14617h = r10;
    }

    public final long a() {
        return this.f14615f;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof sm1) == true) goto L8;
        return false;
    L8:
        sm1 r9 = (sm1) r8;
        if (Intrinsics.c(this.f14610a, r9.f14610a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f14611b, r9.f14611b) == true) goto L15;
        return false;
    L15:
        if (this.f14612c == r9.f14612c) goto L18;
        return false;
    L18:
        if (this.f14613d == r9.f14613d) goto L21;
        return false;
    L21:
        if (this.f14614e == r9.f14614e) goto L24;
        return false;
    L24:
        if (Duration.u(this.f14615f, r9.f14615f) == true) goto L27;
        return false;
    L27:
        if (this.f14616g == r9.f14616g) goto L30;
        return false;
    L30:
        if (this.f14617h == r9.f14617h) goto L32;
        return false;
    L32:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int r3 = this.f14610a.hashCode() * 31;
        int r4 = ke3.a(this.f14611b, r3, 31);
        int r5 = b2.a(this.f14612c, r4, 31);
        int r6 = b2.a(this.f14613d, r5, 31);
        int r7 = b2.a(this.f14614e, r6, 31);
        int r8 = (Duration.K(this.f14615f) + r7) * 31;
        int r9 = (this.f14616g.hashCode() + r8) * 31;
        boolean r10 = this.f14617h;
        ?? r11 = r10;
        if (r10 == false) goto L6;
        r11 = 1;
    L6:
        return r9 + r11;
    }

    public final String toString() {
        return "InternalAttributionInfo(text=" + this.f14610a + ", icons=" + this.f14611b + ", backgroundColor=" + this.f14612c + ", textColor=" + this.f14613d + ", textSize=" + this.f14614e + ", animationInterval=" + Duration.b0(this.f14615f) + ", attributionInfoPlacement=" + this.f14616g + ", allowPubRendering=" + this.f14617h + ")";
    }
}
