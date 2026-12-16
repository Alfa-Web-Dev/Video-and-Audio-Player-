package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zi implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f19951b;

    public zi(String r3, Boolean r4) {
        this.f19950a = r3;
        this.f19951b = r4;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r3) {
        Intrinsics.h(r3, "signals");
        String r4 = this.f19950a;
        if (r4 == null) goto L6;
        PersonallyIdentifiableInformation r5 = r3.personallyIdentifiableInformation;
        r5.amazonFireAdId = r4;
        r5.isAmazonFireAdIdLimitAdTracking = this.f19951b;
        return;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zi) == true) goto L8;
        return false;
    L8:
        zi r6 = (zi) r5;
        if (Intrinsics.c(this.f19950a, r6.f19950a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f19951b, r6.f19951b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f19950a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Boolean r7 = this.f19951b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "AmazonFireAdIdSignal(advertisingId=" + this.f19950a + ", limitAdTracking=" + this.f19951b + ")";
    }
}
