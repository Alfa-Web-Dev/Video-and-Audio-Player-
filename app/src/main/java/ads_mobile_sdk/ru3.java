package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ru3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14023a;

    public ru3(boolean r3) {
        this.f14023a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.isSqueezebackAdRequest = Boolean.valueOf(this.f14023a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ru3) == true) goto L9;
        return false;
    L9:
        if (this.f14023a == ((ru3) r4).f14023a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        boolean r3 = this.f14023a;
        if (r3 == false) goto L6;
        return 1;
    L6:
        return r3 ? 1 : 0;
    }

    public final String toString() {
        return "SqueezebackAdSignal(isSqueezebackRequest=" + this.f14023a + ")";
    }
}
