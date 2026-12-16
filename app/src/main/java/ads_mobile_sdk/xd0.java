package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xd0 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JsonObject f18259a;

    public xd0(JsonObject r3) {
        Intrinsics.h(r3, "consentStateJson");
        this.f18259a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.csrbEcoData = this.f18259a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof xd0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f18259a, ((xd0) r4).f18259a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f18259a.hashCode();
    }

    public final String toString() {
        return "CsrbEcoDataSignal(consentStateJson=" + this.f18259a + ")";
    }
}
