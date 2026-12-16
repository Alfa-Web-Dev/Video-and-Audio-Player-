package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ac1 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IconRequest f330a;

    public ac1(IconRequest r3) {
        Intrinsics.h(r3, "iconRequest");
        this.f330a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.E;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new zb1(this.f330a));
    }
}
