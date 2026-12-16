package ads_mobile_sdk;

import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u4 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f15816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r4 f15817b;

    public u4(w4 r3, r4 r4) {
        Intrinsics.h(r3, "adMetadataHolder");
        Intrinsics.h(r4, "adMetadataChangedEventEmitter");
        this.f15816a = r3;
        this.f15817b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("info");
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        Bundle r7 = pv1.a(r6);
        if (r7 != null) goto L9;
        f34.a("Unable to parse ad metadata info: " + r6, null, 6);
        return Unit.f86163a;
    L9:
        this.f15816a.a(r7);
        Object r8 = this.f15817b.a(r7, r5);
        if (r8 != IntrinsicsKt.g()) goto L13;
        return r8;
    L13:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18734t;
    }
}
