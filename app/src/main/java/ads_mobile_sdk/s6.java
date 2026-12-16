package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class s6 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f14210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f14211b;

    public s6(long r3, long r4) {
        this.f14210a = r3;
        this.f14211b = r4;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r5) {
        Map.Entry r6 = (Map.Entry) r5;
        Intrinsics.h(r6, "<name for destructuring parameter 0>");
        r6 r7 = (r6) r6.getValue();
        if (Duration.o(Duration.S(this.f14210a, r7.f13535a), this.f14211b) < 0) goto L5;
        boolean r8 = true;
    L7:
        return Boolean.valueOf(r8);
    L5:
        r8 = false;
        goto L7
    }
}
