package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class gs0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gs0 f5778a = null;

    static {
        f5778a = new gs0();
    }

    public gs0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Map.Entry r4 = (Map.Entry) r3;
        Intrinsics.h(r4, "it");
        return Boolean.valueOf(((js0) r4.getValue()).h());
    }
}
