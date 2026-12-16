package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hi3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SignalRequest f6247a;

    public hi3(SignalRequest r3) {
        Intrinsics.h(r3, "signalRequest");
        this.f6247a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.T;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new gi3(this.f6247a.F()));
    }
}
