package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class zk3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ol2 f20113a;

    public zk3(ol2 r3) {
        Intrinsics.h(r3, "paidLifecycleWrapper");
        this.f20113a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("enabled");
        if (StringsKt.L(r6, "true", true) == false) goto L5;
    L8:
        ol2 r7 = this.f20113a;
        boolean r8 = Boolean.parseBoolean(r6);
        r7.getClass();
        Object r9 = r7.f11751e.getValue();     // Catch: Exception -> L17
        Intrinsics.g(r9, "getValue(...)");     // Catch: Exception -> L17
        i71 r10 = (i71) ((h71) r9);     // Catch: Exception -> L17
        r10.getClass();     // Catch: Exception -> L17
        monitor-enter(i71.class);     // Catch: Exception -> L17
        r10.f6835a.a(Boolean.valueOf(r8), "paidv2_user_option");     // Catch: Throwable -> L14
        monitor-exit(i71.class);     // Catch: Throwable -> L14
    L20:
        return Unit.f86163a;
    L14:
        th = move-exception;
        throw th;     // Catch: Exception -> L17
    L17:
        e = move-exception;
        f34.a("Exception while setting GpidV2 UserOption", e, 4);
        goto L20
    L5:
        if (StringsKt.L(r6, "false", true) == true) goto L8;
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.A;
    }
}
