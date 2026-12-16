package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class t32 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t32 f15059a = null;

    static {
        f15059a = new t32();
    }

    public t32() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        um1 r4 = (um1) r3;
        Intrinsics.h(r4, "ad");
        return new i32(r4);
    }
}
