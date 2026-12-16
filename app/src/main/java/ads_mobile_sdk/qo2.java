package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class qo2 extends ys {
    public qo2(bz0 r3) {
        Intrinsics.h(r3, "flagValueProvider");
        super(r3);
    }

    public final boolean b() {
        Intrinsics.h("gads:pc:evict_ad_on_impression", "key");
        return ((Boolean) a("gads:pc:evict_ad_on_impression", Boolean.FALSE, ys.f19305b)).booleanValue();
    }

    public final boolean d1() {
        Intrinsics.h("gads:pc:enable_full_waterfall_cache_fill", "key");
        return ((Boolean) a("gads:pc:enable_full_waterfall_cache_fill", Boolean.FALSE, ys.f19305b)).booleanValue();
    }

    public final long e1() {
        Duration.Companion r3 = Duration.f90994b;
        return ((Duration) a("gads:pc:fill_initial_refresh_interval", ar2.a(5, DurationUnit.f91005f, "gads:pc:fill_initial_refresh_interval", "key"), ys.f19313j)).d0();
    }

    public final long f1() {
        Duration.Companion r3 = Duration.f90994b;
        return ((Duration) a("gads:pc:fill_timeout_ms", ar2.a(5, DurationUnit.f91005f, "gads:pc:fill_timeout_ms", "key"), ys.f19313j)).d0();
    }

    public final int g1() {
        Intrinsics.h("gads:pc:max_fill_retry_attempts", "key");
        return ((Number) a("gads:pc:max_fill_retry_attempts", 5, ys.f19309f)).intValue();
    }

    public final boolean h1() {
        Intrinsics.h("gads:pc:pause_auto_refresh_on_app_background", "key");
        return ((Boolean) a("gads:pc:pause_auto_refresh_on_app_background", Boolean.FALSE, ys.f19305b)).booleanValue();
    }
}
