package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ep2 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ep2 f4008a = null;

    static {
        f4008a = new ep2();
    }

    public ep2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Intrinsics.h((r1) r3, "<anonymous parameter 0>");
        r1 r4 = r1.x();
        Intrinsics.g(r4, "getDefaultInstance(...)");
        return r4;
    }
}
