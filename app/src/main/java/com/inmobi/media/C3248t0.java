package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3248t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3199r1 f49266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f49268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte f49270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49271f;

    public C3248t0(C3199r1 r3, String r4, Boolean r5, String r6, byte r7, String r8) {
        Intrinsics.h(r3, "adUnitTelemetry");
        this.f49266a = r3;
        this.f49267b = r4;
        this.f49268c = r5;
        this.f49269d = r6;
        this.f49270e = r7;
        this.f49271f = r8;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3248t0) == true) goto L8;
        return false;
    L8:
        C3248t0 r6 = (C3248t0) r5;
        if (Intrinsics.c(this.f49266a, r6.f49266a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49267b, r6.f49267b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f49268c, r6.f49268c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f49269d, r6.f49269d) == true) goto L21;
        return false;
    L21:
        if (this.f49270e == r6.f49270e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f49271f, r6.f49271f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f49266a.hashCode() * 31;
        String r4 = this.f49267b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Boolean r8 = this.f49268c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (Byte.hashCode(this.f49270e) + ((this.f49269d.hashCode() + ((r7 + r9) * 31)) * 31)) * 31;
        String r11 = this.f49271f;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return r10 + r5;
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "AdNotReadyMetadata(adUnitTelemetry=" + this.f49266a + ", creativeType=" + this.f49267b + ", isRewarded=" + this.f49268c + ", markupType=" + this.f49269d + ", adState=" + this.f49270e + ", impressionId=" + this.f49271f + ")";
    }
}
