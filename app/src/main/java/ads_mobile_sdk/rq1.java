package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class rq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f13953a;

    public rq1(n03 r3) {
        this.f13953a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        AppStats r3 = (AppStats) this.f13953a.get();
        Intrinsics.h(r3, "appStats");
        return Integer.valueOf(r3.priorRequestCount);
    }
}
