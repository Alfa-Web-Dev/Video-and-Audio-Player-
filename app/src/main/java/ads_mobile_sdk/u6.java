package ads_mobile_sdk;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class u6 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f15851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f15852b;

    public u6(long r3, long r4) {
        this.f15851a = r3;
        this.f15852b = r4;
        super(1);
    }

    public final Boolean a(Map.Entry r7) {
        Intrinsics.h(r7, "<name for destructuring parameter 0>");
        ConcurrentHashMap r8 = (ConcurrentHashMap) r7.getValue();
        Set r3 = r8.entrySet();
        final t6 r4 = new t6(this.f15851a, this.f15852b);
        r3.removeIf(new bn4(r4));
        return Boolean.valueOf(r8.isEmpty());
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Map.Entry) r3);
    }

    public static final boolean a(Function1 r3, Object r4) {
        Intrinsics.h(r3, "$tmp0");
        return ((Boolean) r3.invoke(r4)).booleanValue();
    }
}
