package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gc implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5455a;

    public gc(String r3) {
        Intrinsics.h(r3, "querySignal");
        this.f5455a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.adShieldSignal = this.f5455a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof gc) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f5455a, ((gc) r4).f5455a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f5455a.hashCode();
    }

    public final String toString() {
        return "AdSpamSignal(querySignal=" + this.f5455a + ")";
    }
}
