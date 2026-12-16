package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.libraries.ads.mobile.sdk.common.Image;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class lp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f9663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f9664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f9665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9667e;

    public lp1(Drawable r3, Uri r4, double r5, int r6, int r7) {
        Intrinsics.h(r4, "uri");
        this.f9663a = r3;
        this.f9664b = r4;
        this.f9665c = r5;
        this.f9666d = r6;
        this.f9667e = r7;
    }

    public final Image a() {
        return new Image(this.f9663a, this.f9664b, this.f9665c);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof lp1) == true) goto L8;
        return false;
    L8:
        lp1 r9 = (lp1) r8;
        if (Intrinsics.c(this.f9663a, r9.f9663a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f9664b, r9.f9664b) == true) goto L15;
        return false;
    L15:
        if (Double.compare(this.f9665c, r9.f9665c) == 0) goto L18;
        return false;
    L18:
        if (this.f9666d == r9.f9666d) goto L21;
        return false;
    L21:
        if (this.f9667e == r9.f9667e) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        Drawable r3 = this.f9663a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = this.f9664b.hashCode();
        int r6 = (r5 + (r4 * 31)) * 31;
        int r7 = (Double.hashCode(this.f9665c) + r6) * 31;
        int r8 = b2.a(this.f9666d, r7, 31);
        return Integer.hashCode(this.f9667e) + r8;
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "InternalNativeAdImage(drawable=" + this.f9663a + ", uri=" + this.f9664b + ", scale=" + this.f9665c + ", width=" + this.f9666d + ", height=" + this.f9667e + ")";
    }
}
