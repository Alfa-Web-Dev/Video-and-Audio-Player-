package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ol3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f11752a;

    public ol3(Bundle r3) {
        Intrinsics.h(r3, "sharedPreferences");
        this.f11752a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.sharedPreferenceSignals = this.f11752a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ol3) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f11752a, ((ol3) r4).f11752a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f11752a.hashCode();
    }

    public final String toString() {
        return "SharedPreferenceSignal(sharedPreferences=" + this.f11752a + ")";
    }
}
