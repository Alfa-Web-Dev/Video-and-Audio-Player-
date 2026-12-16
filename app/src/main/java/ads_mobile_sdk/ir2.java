package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ir2 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hr2 f7254a;

    public ir2(hr2 r3) {
        Intrinsics.h(r3, "orientation");
        this.f7254a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.phoneOrientation = Integer.valueOf(this.f7254a.f6538a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ir2) == true) goto L9;
        return false;
    L9:
        if (this.f7254a == ((ir2) r4).f7254a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f7254a.hashCode();
    }

    public final String toString() {
        return "PhoneOrientationSignal(orientation=" + this.f7254a + ")";
    }
}
