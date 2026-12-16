package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.InlineParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f47603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InlineParams f47607e;

    public Va(boolean r3, String r4, boolean r5, boolean r6, InlineParams r7) {
        Intrinsics.h(r4, "landingScheme");
        this.f47603a = r3;
        this.f47604b = r4;
        this.f47605c = r5;
        this.f47606d = r6;
        this.f47607e = r7;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Va) == true) goto L8;
        return false;
    L8:
        Va r6 = (Va) r5;
        if (this.f47603a == r6.f47603a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47604b, r6.f47604b) == true) goto L15;
        return false;
    L15:
        if (this.f47605c == r6.f47605c) goto L18;
        return false;
    L18:
        if (this.f47606d == r6.f47606d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f47607e, r6.f47607e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r3 = Boolean.hashCode(this.f47603a) * 31;
        int r4 = (this.f47604b.hashCode() + r3) * 31;
        int r5 = (Boolean.hashCode(this.f47605c) + r4) * 31;
        int r6 = (Boolean.hashCode(this.f47606d) + r5) * 31;
        InlineParams r7 = this.f47607e;
        if (r7 != null) goto L5;
        int r8 = 0;
    L7:
        return r6 + r8;
    L5:
        r8 = r7.hashCode();
        goto L7
    }

    public final String toString() {
        return "LandingPageState(isInAppBrowser=" + this.f47603a + ", landingScheme=" + this.f47604b + ", isCCTEnabled=" + this.f47605c + ", isPartialTabsEnabled=" + this.f47606d + ", inlineParams=" + this.f47607e + ")";
    }

    public /* synthetic */ Va(boolean r7, String r8, boolean r9, int r10) {
        if ((r10 & 2) == 0) goto L5;
        r8 = "DEFAULT";
    L5:
        this(r7, r8, r9, false, null);
    }
}
