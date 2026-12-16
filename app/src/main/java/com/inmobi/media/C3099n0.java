package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3099n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f48767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f48771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f48773h;

    public C3099n0(String r3, Map r4, long r5, String r7, String r8, Map r9, String r10, boolean r11) {
        Intrinsics.h(r3, "clientRequestId");
        Intrinsics.h("im", "integrationTypeString");
        Intrinsics.h(r7, "monetizationContext");
        Intrinsics.h("unifiedSdkJson", "adFormat");
        this.f48766a = r3;
        this.f48767b = r4;
        this.f48768c = r5;
        this.f48769d = r7;
        this.f48770e = r8;
        this.f48771f = r9;
        this.f48772g = r10;
        this.f48773h = r11;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C3099n0) == true) goto L8;
        return false;
    L8:
        C3099n0 r9 = (C3099n0) r8;
        if (Intrinsics.c(this.f48766a, r9.f48766a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c("im", "im") == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f48767b, r9.f48767b) == true) goto L18;
        return false;
    L18:
        if (this.f48768c == r9.f48768c) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f48769d, r9.f48769d) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f48770e, r9.f48770e) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c("unifiedSdkJson", "unifiedSdkJson") == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f48771f, r9.f48771f) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f48772g, r9.f48772g) == true) goto L36;
        return false;
    L36:
        if (this.f48773h == r9.f48773h) goto L39;
        return false;
    L39:
        if (Intrinsics.c(null, null) == true) goto L41;
        return false;
    L41:
        return true;
    }

    public final int hashCode() {
        int r3 = ((this.f48766a.hashCode() * 31) + 3364) * 31;
        Map r4 = this.f48767b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (this.f48769d.hashCode() + ((Long.hashCode(this.f48768c) + ((r3 + r6) * 31)) * 31)) * 31;
        String r8 = this.f48770e;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (((r7 + r9) * 31) + 1309392464) * 31;
        Map r11 = this.f48771f;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f48772g;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return (Boolean.hashCode(this.f48773h) + ((r13 + r5) * 31)) * 31;
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "AdMetaData(clientRequestId=" + this.f48766a + ", integrationTypeString=im, extras=" + this.f48767b + ", imPlacementId=" + this.f48768c + ", monetizationContext=" + this.f48769d + ", adType=" + this.f48770e + ", adFormat=unifiedSdkJson, adSpecificRequestParams=" + this.f48771f + ", keywords=" + this.f48772g + ", isApplicationMutedByPub=" + this.f48773h + ", extraInfo=null)";
    }
}
