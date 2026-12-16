package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class hd0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hd0 f6101a = null;

    static {
        f6101a = new hd0();
    }

    public hd0() {
        super(1);
    }

    public static String a(cd0 r4) {
        Intrinsics.h(r4, "it");
        long r3 = Duration.S(r4.a(), r4.f1913b.a());
        return r4.f1912a + "." + Duration.B(r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((cd0) r3);
    }
}
