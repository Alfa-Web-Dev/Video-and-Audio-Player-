package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class A6 extends C6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaView f46254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3045kl f46255b;

    public A6(MediaView r3, C3045kl r4) {
        Intrinsics.h(r3, "mediaView");
        this.f46254a = r3;
        this.f46255b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof A6) == true) goto L8;
        return false;
    L8:
        A6 r6 = (A6) r5;
        if (Intrinsics.c(this.f46254a, r6.f46254a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46255b, r6.f46255b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46254a.hashCode() * 31;
        C3045kl r4 = this.f46255b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "Success(mediaView=" + this.f46254a + ", vastBeaconData=" + this.f46255b + ")";
    }
}
