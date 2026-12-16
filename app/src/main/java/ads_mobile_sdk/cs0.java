package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cs0 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f2290b;

    public cs0(String r3, Long r4) {
        this.f2289a = r3;
        this.f2290b = r4;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        String r4 = this.f2289a;
        if (r4 == null) goto L8;
        Long r5 = this.f2290b;
        if (r5 == null) goto L9;
        r3.clientEoid = r4;
        r3.clientEoidTimestampInMs = r5;
        return;
    L9:
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof cs0) == true) goto L8;
        return false;
    L8:
        cs0 r6 = (cs0) r5;
        if (Intrinsics.c(this.f2289a, r6.f2289a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f2290b, r6.f2290b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f2289a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Long r7 = this.f2290b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "EoidSignal(eoid=" + this.f2289a + ", timestampMs=" + this.f2290b + ")";
    }
}
