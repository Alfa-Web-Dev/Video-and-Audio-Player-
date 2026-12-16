package ads_mobile_sdk;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class xo2 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xo2 f18512a = null;

    static {
        f18512a = new xo2();
    }

    public xo2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        String r4 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) r3).byteValue())}, 1));
        Intrinsics.g(r4, "format(...)");
        return r4;
    }
}
