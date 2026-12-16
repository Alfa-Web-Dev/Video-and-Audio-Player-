package ads_mobile_sdk;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ej3 extends ys {
    public ej3(bz0 r3) {
        Intrinsics.h(r3, "flagValueProvider");
        super(r3);
    }

    public final long d1() {
        Duration.Companion r3 = Duration.f90994b;
        return ((Duration) a("gads:js_eng_flag:timeout_millis", ar2.a(10, DurationUnit.f91004e, "gads:js_eng_flag:timeout_millis", "key"), ys.f19313j)).d0();
    }

    public final long e1() {
        Duration.Companion r3 = Duration.f90994b;
        return ((Duration) a("gads:js_eng_full_load:timeout_millis", ar2.a(60, DurationUnit.f91004e, "gads:js_eng_full_load:timeout_millis", "key"), ys.f19313j)).d0();
    }

    public final List f1() {
        List r3 = CollectionsKt.q(new String[]{"/noop", "/updateActiveView", "/trackActiveViewUnit", "/jsLoaded", "/impressionRecorded", "/refresh", "/requestReload", "/navigation", "/closeStoreOverlay", "/instrument"});
        Intrinsics.h("gads:missing_gmsg_handlers_to_ignore", "key");
        Intrinsics.h(r3, "defaultValue");
        return (List) a("gads:missing_gmsg_handlers_to_ignore", r3, ys.f19310g);
    }

    public final long g1() {
        Duration.Companion r3 = Duration.f90994b;
        return ((Duration) a("gads:sdk_core_ttl_seconds", ar2.a(30, DurationUnit.f91007h, "gads:sdk_core_ttl_seconds", "key"), ys.f19315l)).d0();
    }

    public final boolean h1() {
        Intrinsics.h("gads:sync_h5_local_storage_update:enabled", "key");
        return ((Boolean) a("gads:sync_h5_local_storage_update:enabled", Boolean.FALSE, ys.f19305b)).booleanValue();
    }
}
