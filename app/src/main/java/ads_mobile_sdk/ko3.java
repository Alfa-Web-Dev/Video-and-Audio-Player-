package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ko3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8801a;

    public ko3(String r3) {
        this.f8801a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.adResponseEncryptionKey = this.f8801a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ko3) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f8801a, ((ko3) r4).f8801a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f8801a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "SignalGenerationResponseKeySignal(encryptionKey=" + this.f8801a + ")";
    }
}
