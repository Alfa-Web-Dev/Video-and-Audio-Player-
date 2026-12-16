package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xw3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uj3 f18607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18609d;

    public xw3(int r3, uj3 r4, String r5, ArrayList r6) {
        Intrinsics.h(r6, "interactionTypes");
        this.f18606a = r3;
        this.f18607b = r4;
        this.f18608c = r5;
        this.f18609d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof xw3) == true) goto L8;
        return false;
    L8:
        xw3 r6 = (xw3) r5;
        if (this.f18606a == r6.f18606a) goto L12;
        return false;
    L12:
        if (this.f18607b == r6.f18607b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f18608c, r6.f18608c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f18609d, r6.f18609d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f18606a) * 31;
        uj3 r4 = this.f18607b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f18608c;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return this.f18609d.hashCode() + ((r7 + r5) * 31);
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "SwipeableInterstitialAdConfig(requiredScreenHoldSec=" + this.f18606a + ", videoAutoPlayStartTime=" + this.f18607b + ", interactionUrl=" + this.f18608c + ", interactionTypes=" + this.f18609d + ")";
    }
}
