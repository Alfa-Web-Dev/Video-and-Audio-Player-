package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class rr2 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13969a;

    public rr2(boolean r3) {
        this.f13969a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.isPictureInPictureAdRequest = Boolean.valueOf(this.f13969a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof rr2) == true) goto L9;
        return false;
    L9:
        if (this.f13969a == ((rr2) r4).f13969a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        boolean r3 = this.f13969a;
        if (r3 == false) goto L6;
        return 1;
    L6:
        return r3 ? 1 : 0;
    }

    public final String toString() {
        return "PictureInPictureAdSignal(isPipRequest=" + this.f13969a + ")";
    }
}
