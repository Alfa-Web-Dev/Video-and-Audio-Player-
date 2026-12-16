package ads_mobile_sdk;

import android.view.View;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pc2 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w42 f12255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f42 f12256b;

    public pc2(w42 r3, f42 r4) {
        Intrinsics.h(r3, "nativeAdCore");
        Intrinsics.h(r4, "nativeAdAssets");
        this.f12255a = r3;
        this.f12256b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        d42 r6 = this.f12256b.f4308b;
        if (r6 != null) goto L5;
        int r7 = -1;
    L6:
        if (r7 == (-1)) goto L23;
        if (r7 != 1) goto L10;
        z62 r8 = (z62) this.f12255a.f17374c.get();
        if (r8 == null) goto L21;
        a72 r9 = (a72) r8;
        View r10 = r9.b("3010");
        if (r10 == null) goto L21;
        r9.onClick(r10);
    L21:
        return Unit.f86163a;
    L10:
        if (r7 != 2) goto L21;
        this.f12255a.a("_videoMediaView");
        goto L21
    L23:
        return Unit.f86163a;
    L5:
        r7 = oc2.f11543a[r6.ordinal()];
        goto L6
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.L;
    }
}
