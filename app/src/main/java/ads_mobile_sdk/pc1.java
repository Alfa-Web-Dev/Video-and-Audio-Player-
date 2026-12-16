package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pc1 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f12254a;

    public pc1(Map r3) {
        Intrinsics.h(r3, "inMemorySdkCoreData");
        this.f12254a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        if (this.f12254a.isEmpty() == true) goto L6;
        r3.inMemorySdkCoreData = this.f12254a;
        return;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof pc1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f12254a, ((pc1) r4).f12254a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12254a.hashCode();
    }

    public final String toString() {
        return "InMemorySdkCoreDataSignal(inMemorySdkCoreData=" + this.f12254a + ")";
    }
}
