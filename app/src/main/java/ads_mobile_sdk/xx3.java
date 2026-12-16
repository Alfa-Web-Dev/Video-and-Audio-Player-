package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;
import java.util.Optional;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;

/* JADX INFO: loaded from: classes.dex */
public final class xx3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f18613a;

    public xx3(Optional r3) {
        Intrinsics.h(r3, "requestOptional");
        this.f18613a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2498f;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r9) {
        SwipeableInterstitialRequest r10 = (SwipeableInterstitialRequest) OptionalsKt.b(this.f18613a);
        if (r10 == null) goto L5;
        boolean r3 = true;
    L6:
        Boolean r4 = null;
        if (r10 == null) goto L9;
        Integer r5 = Boxing.e(r10.n());
    L10:
        if (r10 == null) goto L12;
        Boolean r6 = Boxing.a(r10.q());
    L13:
        if (r10 == null) goto L17;
        NativeAd.SwipeGestureDirection r7 = r10.i();
        if (r7 == null) goto L17;
        Integer r8 = Boxing.e(r7.d());
    L18:
        if (r10 == null) goto L21;
        r4 = Boxing.a(r10.d());
    L21:
        return new u21(new wx3(r3, r5, r6, r8, r4));
    L17:
        r8 = null;
        goto L18
    L12:
        r6 = null;
        goto L13
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = false;
        goto L6
    }
}
