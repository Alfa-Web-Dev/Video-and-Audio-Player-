package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.squeezeback.SqueezebackAdRequest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class su3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseRequest f14791a;

    public su3(BaseRequest r3) {
        Intrinsics.h(r3, "baseRequest");
        this.f14791a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.W;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new ru3(this.f14791a instanceof SqueezebackAdRequest));
    }
}
