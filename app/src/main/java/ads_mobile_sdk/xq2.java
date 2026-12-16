package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xq2 implements u50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f18532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final iz0 f18533b;

    public xq2(x40 r3, iz0 r4) {
        Intrinsics.h(r3, "consentManager");
        Intrinsics.h(r4, "flags");
        this.f18532a = r3;
        this.f18533b = r4;
    }

    @Override // ads_mobile_sdk.u50
    public final Object a(Map r6, Continuation r7) {
        String r3 = (String) r6.get("key");
        String r8 = (String) r6.get("value");
        if (r3 == null) goto L19;
        if (r3.length() == 0) goto L19;
        if (Intrinsics.c(r3, "cachedMediaIds") == false) goto L13;
        iz0 r4 = this.f18533b;
        r4.getClass();
        Intrinsics.h("gads:cached_media_ids_signal:enabled", "key");
        if (((Boolean) r4.a("gads:cached_media_ids_signal:enabled", Boolean.FALSE, ys.f19305b)).booleanValue() == true) goto L13;
        return Unit.f86163a;
    L13:
        x40 r5 = this.f18532a;
        r5.getClass();
        Object r9 = x40.a(r5, r3, r8, r7);
        if (r9 != IntrinsicsKt.g()) goto L17;
        return r9;
    L17:
        return Unit.f86163a;
    L19:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18708a0;
    }
}
