package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.InlineParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2943gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3298v0 f48341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f48345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f48348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f48349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3175q1 f48350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3067li f48351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f48352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InlineParams f48353m;

    public C2943gi(C3298v0 r3, String r4, String r5, String r6, int r7, String r8, String r9, boolean r10, int r11, C3175q1 r12, C3067li r13, String r14, InlineParams r15) {
        Intrinsics.h(r3, "placement");
        Intrinsics.h(r4, "markupType");
        Intrinsics.h(r5, "impressionId");
        Intrinsics.h(r6, "telemetryMetadataBlob");
        Intrinsics.h(r8, "creativeType");
        Intrinsics.h(r9, "creativeId");
        this.f48341a = r3;
        this.f48342b = r4;
        this.f48343c = r5;
        this.f48344d = r6;
        this.f48345e = r7;
        this.f48346f = r8;
        this.f48347g = r9;
        this.f48348h = r10;
        this.f48349i = r11;
        this.f48350j = r12;
        this.f48351k = r13;
        this.f48352l = r14;
        this.f48353m = r15;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2943gi) == true) goto L8;
        return false;
    L8:
        C2943gi r6 = (C2943gi) r5;
        if (Intrinsics.c(this.f48341a, r6.f48341a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f48342b, r6.f48342b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f48343c, r6.f48343c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f48344d, r6.f48344d) == true) goto L21;
        return false;
    L21:
        if (this.f48345e == r6.f48345e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f48346f, r6.f48346f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f48347g, r6.f48347g) == true) goto L30;
        return false;
    L30:
        if (this.f48348h == r6.f48348h) goto L33;
        return false;
    L33:
        if (this.f48349i == r6.f48349i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f48350j, r6.f48350j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f48351k, r6.f48351k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f48352l, r6.f48352l) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f48353m, r6.f48353m) == true) goto L47;
        return false;
    L47:
        return true;
    }

    public final int hashCode() {
        int r3 = AbstractC2917fi.a(this.f48349i, (Boolean.hashCode(this.f48348h) + ((this.f48347g.hashCode() + ((this.f48346f.hashCode() + AbstractC2917fi.a(this.f48345e, (this.f48344d.hashCode() + ((this.f48343c.hashCode() + ((this.f48342b.hashCode() + (this.f48341a.hashCode() * 31)) * 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31, 31);
        C3175q1 r4 = this.f48350j;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        C3067li r8 = this.f48351k;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.f48352l;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        InlineParams r14 = this.f48353m;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return r13 + r5;
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = Integer.hashCode(r8.f48686a);
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.f48341a + ", markupType=" + this.f48342b + ", impressionId=" + this.f48343c + ", telemetryMetadataBlob=" + this.f48344d + ", internetAvailabilityAdRetryCount=" + this.f48345e + ", creativeType=" + this.f48346f + ", creativeId=" + this.f48347g + ", isRewarded=" + this.f48348h + ", adIndex=" + this.f48349i + ", adUnitTelemetryData=" + this.f48350j + ", renderViewTelemetryData=" + this.f48351k + ", renderViewId=" + this.f48352l + ", inlineParams=" + this.f48353m + ")";
    }
}
