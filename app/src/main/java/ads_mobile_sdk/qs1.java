package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qs1 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f13247a;

    public qs1(Boolean r3) {
        this.f13247a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        Boolean r4 = this.f13247a;
        if (r4 == null) goto L6;
        r3.isDeviceHeld = r4;
        return;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof qs1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f13247a, ((qs1) r4).f13247a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Boolean r3 = this.f13247a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "IsDeviceHeldSignal(isHeld=" + this.f13247a + ")";
    }
}
