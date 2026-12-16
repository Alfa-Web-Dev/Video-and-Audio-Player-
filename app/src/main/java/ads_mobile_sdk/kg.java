package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class kg implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f8604a;

    public kg(Map r3) {
        Intrinsics.h(r3, "adapterNameToVersionsMap");
        this.f8604a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.adapterVersionData.putAll(this.f8604a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof kg) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f8604a, ((kg) r4).f8604a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f8604a.hashCode();
    }

    public final String toString() {
        return "AdapterVersionsSignal(adapterNameToVersionsMap=" + this.f8604a + ")";
    }
}
