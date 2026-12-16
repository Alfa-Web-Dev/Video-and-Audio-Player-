package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i4 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6775a;

    public i4(boolean r3) {
        this.f6775a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        if (this.f6775a == false) goto L5;
        String r4 = "1";
    L6:
        r3.adIdPermission = r4;
        return;
    L5:
        r4 = "0";
        goto L6
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof i4) == true) goto L9;
        return false;
    L9:
        if (this.f6775a == ((i4) r4).f6775a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        boolean r3 = this.f6775a;
        if (r3 == false) goto L6;
        return 1;
    L6:
        return r3 ? 1 : 0;
    }

    public final String toString() {
        return "AdIdPermissionSignal(adIdPermissionStatus=" + this.f6775a + ")";
    }
}
