package ads_mobile_sdk;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hz implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6652a;

    public hz(n03 r3) {
        this.f6652a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        zy r3 = (zy) this.f6652a.get();
        Intrinsics.h(r3, "clock");
        r3.getClass();
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
