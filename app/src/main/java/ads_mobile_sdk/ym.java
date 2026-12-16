package ads_mobile_sdk;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ym implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppSetIdInfo f19186a;

    public ym(AppSetIdInfo r3) {
        this.f19186a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        AppSetIdInfo r4 = this.f19186a;
        if (r4 == null) goto L6;
        PersonallyIdentifiableInformation r5 = r3.personallyIdentifiableInformation;
        r5.appSetId = r4.getId();
        r5.appSetIdScope = Integer.valueOf(this.f19186a.getScope());
        return;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ym) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f19186a, ((ym) r4).f19186a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        AppSetIdInfo r3 = this.f19186a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "AppSetIdInfoSignal(appSetIdInfo=" + this.f19186a + ")";
    }
}
