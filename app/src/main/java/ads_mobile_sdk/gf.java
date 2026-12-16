package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gf {
    public static ff a(AdapterStatus.InitializationState r3, String r4, int r5) {
        Intrinsics.h(r3, "initializationState");
        Intrinsics.h(r4, "description");
        return new ff(r3, r4, r5);
    }

    public static /* synthetic */ ff b(AdapterStatus.InitializationState r3, String r4, int r5) {
        if ((r5 & 1) == 0) goto L6;
        r3 = AdapterStatus.InitializationState.f33833b;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = "";
    L9:
        return a(r3, r4, 0);
    }
}
