package ads_mobile_sdk;

import android.util.Log;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class qz0 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f13433a;

    public qz0(CoroutineScope r3) {
        Intrinsics.h(r3, "uiScope");
        this.f13433a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("height");
        if (r6 == null) goto L5;
        Integer r7 = StringsKt.y(r6);
    L6:
        if (r7 == null) goto L11;
        if (r3.a() == r7.intValue()) goto L11;
        r3.a(r7.intValue());
        Log.v("GoogleMobileAds", "New fluid height: " + r7);
        f34.a(this.f13433a, null, new pz0(r3, null), 3);
    L11:
        return Unit.f86163a;
    L5:
        r7 = null;
        goto L6
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18710b0;
    }
}
