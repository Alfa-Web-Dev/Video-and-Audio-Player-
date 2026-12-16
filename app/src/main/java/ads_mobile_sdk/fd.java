package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class fd implements tk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd f4535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BaseRequest f4536b;

    public fd(cd r3, BaseRequest r4) {
        Intrinsics.h(r3, "adUnitStatsTracker");
        Intrinsics.h(r4, "baseRequest");
        this.f4535a = r3;
        this.f4536b = r4;
    }

    @Override // ads_mobile_sdk.tk1
    public final Object q(Continuation r4) {
        cd r5 = this.f4535a;
        String r3 = this.f4536b.t();
        if (r3 == null) goto L16;
        Object r6 = r5.f1908a;
        monitor-enter(r6);
        Integer r7 = (Integer) r5.f1909b.get(r3);     // Catch: Throwable -> L9
        if (r7 != null) goto L11;
        r7 = 0;     // Catch: Throwable -> L9
    L11:
        Intrinsics.e(r7);     // Catch: Throwable -> L9
        int r8 = r7.intValue();     // Catch: Throwable -> L9
        r5.f1909b.put(r3, Integer.valueOf(r8 + 1));     // Catch: Throwable -> L9
        Unit r9 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(r6);
    L18:
        return Unit.f86163a;
    L9:
        th = move-exception;
        throw th;
    L16:
        r5.getClass();
        goto L18
    }
}
