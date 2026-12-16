package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Sg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InMobiNativeViewData f47432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaView f47433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f47434c;

    public Sg(InMobiNativeViewData r3, MediaView r4, View r5) {
        Intrinsics.h(r3, "pubView");
        this.f47432a = r3;
        this.f47433b = r4;
        this.f47434c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Sg) == true) goto L8;
        return false;
    L8:
        Sg r6 = (Sg) r5;
        if (Intrinsics.c(this.f47432a, r6.f47432a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47433b, r6.f47433b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47434c, r6.f47434c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47432a.hashCode() * 31;
        MediaView r4 = this.f47433b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        View r8 = this.f47434c;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "PublisherNativeViewData(pubView=" + this.f47432a + ", mediaView=" + this.f47433b + ", adChoice=" + this.f47434c + ")";
    }
}
