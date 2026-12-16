package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j91 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i91 f7631a;

    public j91(i91 r3) {
        Intrinsics.h(r3, "holdingHand");
        this.f7631a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.holdingHand = this.f7631a.f6890a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j91) == true) goto L9;
        return false;
    L9:
        if (this.f7631a == ((j91) r4).f7631a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f7631a.hashCode();
    }

    public final String toString() {
        return "HandSignal(holdingHand=" + this.f7631a + ")";
    }
}
