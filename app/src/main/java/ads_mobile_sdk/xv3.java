package ads_mobile_sdk;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class xv3 implements zl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd f18598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Optional f18601d;

    public xv3(cd r3, qo r4, String r5, long r6, Optional r7) {
        Intrinsics.h(r3, "adUnitStatsTracker");
        Intrinsics.h(r4, "appStatsTracker");
        Intrinsics.h(r5, "requestId");
        Intrinsics.h(r7, "isPersistentCacheFillRequest");
        this.f18598a = r3;
        this.f18599b = r5;
        this.f18600c = r6;
        this.f18601d = r7;
    }

    @Override // ads_mobile_sdk.zl1
    public final Object c(Continuation r5) {
        if (Intrinsics.c(OptionalsKt.b(this.f18601d), Boxing.a(true)) == true) goto L5;
        cd r6 = this.f18598a;
        String r3 = this.f18599b;
        long r4 = this.f18600c;
        r6.getClass();
        Intrinsics.h(r3, "requestId");
        ConcurrentHashMap r7 = r6.f1910c;
        Duration.Companion r8 = Duration.f90994b;
        r7.put(r3, Duration.k(DurationKt.t(r4, DurationUnit.f91003d)));
        return Unit.f86163a;
    L5:
        return Unit.f86163a;
    }
}
