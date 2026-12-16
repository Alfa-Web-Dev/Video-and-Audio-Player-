package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdRequest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class sr2 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseRequest f14753a;

    public sr2(BaseRequest r3) {
        Intrinsics.h(r3, "baseRequest");
        this.f14753a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2492b0;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new rr2(this.f14753a instanceof PictureInPictureAdRequest));
    }
}
