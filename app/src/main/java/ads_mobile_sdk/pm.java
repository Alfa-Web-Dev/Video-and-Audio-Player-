package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pm implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12478a;

    public pm(List r3) {
        Intrinsics.h(r3, "grantedPermissionsList");
        this.f12478a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        r3.grantedPermissions.addAll(this.f12478a);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof pm) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f12478a, ((pm) r4).f12478a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12478a.hashCode();
    }

    public final String toString() {
        return "AppPermissionsSignal(grantedPermissionsList=" + this.f12478a + ")";
    }
}
