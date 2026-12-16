package ads_mobile_sdk;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class bv1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv1 f1542a = null;

    static {
        f1542a = new bv1();
    }

    public bv1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Map r4 = (Map) r3;
        Intrinsics.h(r4, "handlers");
        CollectionsKt.I(r4.values(), av1.f758a);
        return Boolean.valueOf(r4.isEmpty());
    }
}
