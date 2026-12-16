package ads_mobile_sdk;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12550a;

    public pq1(n03 r3) {
        this.f12550a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        zy r3 = (zy) this.f12550a.get();
        Intrinsics.h(r3, "clock");
        r3.getClass();
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
