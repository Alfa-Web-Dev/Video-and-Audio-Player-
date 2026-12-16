package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.PersonallyIdentifiableInformation;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class um2 implements um3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g71 f16200a;

    public um2(g71 r3) {
        this.f16200a = r3;
    }

    @Override // ads_mobile_sdk.um3
    public final void a(Signals r11) {
        Intrinsics.h(r11, "signals");
        g71 r3 = this.f16200a;
        if (r3 == null) goto L14;
        String r4 = r3.f5384a;
        if (r4 == null) goto L15;
        long r5 = r3.f5385b;
        if (r5 <= 0) goto L16;
        long r6 = (r5 - 978307200000L) / ((long) 1000);
        PersonallyIdentifiableInformation r12 = r11.personallyIdentifiableInformation;
        r12.perAppIdV1 = r4;
        r12.paidV1CreationTimeMilliseconds = Long.valueOf(r5);
        if (r6 >= 0) goto L11;
        long r7 = 0L;
    L12:
        r12.paidV1CreationTimeSeconds = r7;
        return;
    L11:
        r7 = Long.valueOf(r6);
        goto L12
    L16:
        return;
    L15:
        return;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof um2) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f16200a, ((um2) r4).f16200a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        g71 r3 = this.f16200a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "PerAppIdV1Signal(paidV1Info=" + this.f16200a + ")";
    }
}
