package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class dd implements el1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BaseRequest f2703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cd f2704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zy f2705d;

    public dd(String r3, BaseRequest r4, cd r5, zy r6) {
        Intrinsics.h(r3, "requestId");
        Intrinsics.h(r4, "baseRequest");
        Intrinsics.h(r5, "adUnitStatsTracker");
        Intrinsics.h(r6, "clock");
        this.f2702a = r3;
        this.f2703b = r4;
        this.f2704c = r5;
        this.f2705d = r6;
    }

    @Override // ads_mobile_sdk.el1
    public final Object a(m21 r3, ResponseInfo r4, Continuation r5) {
        cd r6 = this.f2704c;
        String r7 = this.f2702a;
        r6.getClass();
        Intrinsics.h(r7, "requestId");
        r6.f1910c.remove(r7);
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.el1
    public final Object a(ik3 r5, l2 r6, ResponseInfo r7, Continuation r8) {
        cd r9 = this.f2704c;
        String r10 = this.f2702a;
        String r11 = this.f2703b.t();
        this.f2705d.getClass();
        long r3 = SystemClock.elapsedRealtime();
        r9.getClass();
        Intrinsics.h(r10, "requestId");
        Duration r12 = (Duration) r9.f1910c.remove(r10);
        if (r12 == null) goto L8;
        r12.d0();
        if (r11 == null) goto L8;
        ConcurrentHashMap r13 = r9.f1911d;
        Duration.Companion r14 = Duration.f90994b;
        r13.put(r11, Duration.k(Duration.S(DurationKt.t(r3, DurationUnit.f91003d), r12.d0())));
    L8:
        return Unit.f86163a;
    }
}
