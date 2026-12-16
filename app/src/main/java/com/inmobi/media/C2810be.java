package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2810be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InMobiNativeImage f47971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f47973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f47975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaView f47977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f47978j;

    public C2810be(String r3, String r4, InMobiNativeImage r5, String r6, JSONObject r7, String r8, Float r9, boolean r10, MediaView r11, View r12) {
        Intrinsics.h(r5, "iconImage");
        Intrinsics.h(r7, "extras");
        this.f47969a = r3;
        this.f47970b = r4;
        this.f47971c = r5;
        this.f47972d = r6;
        this.f47973e = r7;
        this.f47974f = r8;
        this.f47975g = r9;
        this.f47976h = r10;
        this.f47977i = r11;
        this.f47978j = r12;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2810be) == true) goto L8;
        return false;
    L8:
        C2810be r6 = (C2810be) r5;
        if (Intrinsics.c(this.f47969a, r6.f47969a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47970b, r6.f47970b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47971c, r6.f47971c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f47972d, r6.f47972d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f47973e, r6.f47973e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f47974f, r6.f47974f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f47975g, r6.f47975g) == true) goto L30;
        return false;
    L30:
        if (this.f47976h == r6.f47976h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f47977i, r6.f47977i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f47978j, r6.f47978j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f47969a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f47970b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (this.f47971c.hashCode() + ((r6 + r8) * 31)) * 31;
        String r10 = this.f47972d;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (this.f47973e.hashCode() + ((r9 + r11) * 31)) * 31;
        String r13 = this.f47974f;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        Float r16 = this.f47975g;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (Boolean.hashCode(this.f47976h) + ((r15 + r17) * 31)) * 31;
        MediaView r19 = this.f47977i;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        View r22 = this.f47978j;
        if (r22 == null) goto L31;
        r4 = r22.hashCode();
    L31:
        return r21 + r4;
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "NativePubData(title=" + this.f47969a + ", description=" + this.f47970b + ", iconImage=" + this.f47971c + ", ctaText=" + this.f47972d + ", extras=" + this.f47973e + ", sponsored=" + this.f47974f + ", adRating=" + this.f47975g + ", isVideo=" + this.f47976h + ", mediaView=" + this.f47977i + ", adChoiceIcon=" + this.f47978j + ")";
    }
}
