package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class t6 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f15142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f15143b;

    public t6(long r3, long r4) {
        this.f15142a = r3;
        this.f15143b = r4;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r5) {
        Map.Entry r6 = (Map.Entry) r5;
        Intrinsics.h(r6, "<name for destructuring parameter 0>");
        long r3 = ((Duration) r6.getValue()).d0();
        long r4 = this.f15142a;
        Intrinsics.e(Duration.k(r3));
        if (Duration.o(Duration.S(r4, r3), this.f15143b) < 0) goto L5;
        boolean r7 = true;
    L7:
        return Boolean.valueOf(r7);
    L5:
        r7 = false;
        goto L7
    }
}
