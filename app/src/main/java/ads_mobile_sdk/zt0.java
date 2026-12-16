package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zt0 {
    public zt0() {
    }

    public static au0 a(z21 r3) {
        Intrinsics.h(r3, "result");
        if ((r3 instanceof u21) == false) goto L7;
        return au0.f724c;
    L7:
        if ((r3 instanceof v21) == false) goto L11;
        return au0.f726e;
    L11:
        if ((r3 instanceof n21) == false) goto L19;
        if ((((n21) r3).f10591c instanceof CancellationException) == false) goto L17;
        return au0.f728g;
    L17:
        return au0.f729h;
    L19:
        if ((r3 instanceof p21) == false) goto L31;
        int r4 = ((p21) r3).f12026c.a().intValue();
        if (r4 != LoadAdError.ErrorCode.f33719h.d()) goto L25;
        return au0.f727f;
    L25:
        if (r4 != LoadAdError.ErrorCode.f33716e.d()) goto L29;
        return au0.f725d;
    L29:
        return au0.f730i;
    L31:
        return au0.f730i;
    }
}
