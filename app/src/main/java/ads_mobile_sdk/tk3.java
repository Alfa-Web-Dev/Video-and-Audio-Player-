package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class tk3 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15494a;

    public tk3(String r3) {
        this.f15494a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.sessionId = this.f15494a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof tk3) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f15494a, ((tk3) r4).f15494a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f15494a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "SessionIdSignal(sessionId=" + this.f15494a + ")";
    }
}
