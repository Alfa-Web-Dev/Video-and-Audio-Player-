package ads_mobile_sdk;

import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ww1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nu0 f17919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l2 f17920b;

    public ww1(nu0 r3, l2 r4) {
        Intrinsics.h(r3, "firebaseAnalyticsAdapter");
        Intrinsics.h(r4, "adConfiguration");
        this.f17919a = r3;
        this.f17920b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("eventName");
        if (r6 == null) goto L5;
        String r7 = (String) r4.get("eventId");
        if (r7 == null) goto L9;
        ku0 r8 = ku0.f8925b;
        if (Intrinsics.c(r6, "_ac") == true) goto L15;
        r8 = ku0.f8926c;
        if (Intrinsics.c(r6, "_ai") == true) goto L15;
        return Unit.f86163a;
    L15:
        nu0 r9 = this.f17919a;
        Bundle r10 = this.f17920b.f9057q;
        r9.getClass();
        Unit r11 = nu0.a(r9, r8, r10, r7);
        if (r11 != IntrinsicsKt.g()) goto L19;
        return r11;
    L19:
        return Unit.f86163a;
    L9:
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.V;
    }
}
