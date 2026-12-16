package ads_mobile_sdk;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class jv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zy f8127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8128b;

    public jv(zy r3, long r4) {
        Intrinsics.h(r3, "clock");
        this.f8127a = r3;
        this.f8128b = r4;
    }

    public final boolean a() {
        Duration.Companion r3 = Duration.f90994b;
        this.f8127a.getClass();
        if (Duration.o(DurationKt.t(SystemClock.elapsedRealtime(), DurationUnit.f91003d), this.f8128b) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public /* synthetic */ jv(zy r3, long r4, int r5) {
        this(r3, r4);
    }
}
