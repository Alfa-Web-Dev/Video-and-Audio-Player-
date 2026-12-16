package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r93 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13589a;

    public r93(String r3) {
        Intrinsics.h(r3, "requestId");
        this.f13589a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.requestId = this.f13589a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof r93) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f13589a, ((r93) r4).f13589a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f13589a.hashCode();
    }

    public final String toString() {
        return "RequestIdSignal(requestId=" + this.f13589a + ")";
    }
}
