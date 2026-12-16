package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pc implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12229a;

    public pc(ArrayList r3) {
        Intrinsics.h(r3, "adTypes");
        this.f12229a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.adTypes.addAll(this.f12229a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof pc) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f12229a, ((pc) r4).f12229a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12229a.hashCode();
    }

    public final String toString() {
        return "AdTypeSignal(adTypes=" + this.f12229a + ")";
    }
}
