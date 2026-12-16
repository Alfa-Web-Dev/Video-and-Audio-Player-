package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdRequest f3521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestConfiguration f3522b;

    public /* synthetic */ e81(AdRequest r3) {
        this(r3, null);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e81) == true) goto L8;
        return false;
    L8:
        e81 r6 = (e81) r5;
        if (Intrinsics.c(this.f3521a, r6.f3521a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f3522b, r6.f3522b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f3521a.hashCode() * 31;
        RequestConfiguration r4 = this.f3522b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "H5LoadParams(adRequest=" + this.f3521a + ", requestConfiguration=" + this.f3522b + ")";
    }

    public e81(AdRequest r3, RequestConfiguration r4) {
        Intrinsics.h(r3, "adRequest");
        this.f3521a = r3;
        this.f3522b = r4;
    }
}
