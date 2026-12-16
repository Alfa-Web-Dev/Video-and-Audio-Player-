package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g44 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5336a;

    public g44(String r3) {
        this.f5336a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        String r4 = this.f5336a;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.length() > 0) goto L8;
        r4 = null;
    L8:
        if (r4 == null) goto L12;
        r3.personallyIdentifiableInformation.adsId = r4;
        return;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof g44) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f5336a, ((g44) r4).f5336a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f5336a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "TrustlessTokenSignal(trustlessToken=" + this.f5336a + ")";
    }
}
