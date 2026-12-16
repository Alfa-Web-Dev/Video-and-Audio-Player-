package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class i14 implements VideoController.VideoLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f42 f6695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineScope f6696b;

    public i14(f42 r3, CoroutineScope r4) {
        Intrinsics.h(r3, "nativeAdAssets");
        Intrinsics.h(r4, "uiScope");
        this.f6695a = r3;
        this.f6696b = r4;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        VideoController r3 = this.f6695a.f4319m;
        if (r3 == null) goto L8;
        VideoController.VideoLifecycleCallbacks r4 = r3.getVideoLifecycleCallbacks();
        if (r4 == null) goto L9;
        f34.a(this.f6696b, null, new b14(r4, null), 3);
        return;
    L9:
        return;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoMute(boolean r5) {
        VideoController r3 = this.f6695a.f4319m;
        if (r3 == null) goto L8;
        VideoController.VideoLifecycleCallbacks r4 = r3.getVideoLifecycleCallbacks();
        if (r4 == null) goto L9;
        f34.a(this.f6696b, null, new d14(r4, null, r5), 3);
        return;
    L9:
        return;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        VideoController r3 = this.f6695a.f4319m;
        if (r3 == null) goto L8;
        VideoController.VideoLifecycleCallbacks r4 = r3.getVideoLifecycleCallbacks();
        if (r4 == null) goto L9;
        f34.a(this.f6696b, null, new f14(r4, null), 3);
        return;
    L9:
        return;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoPlay() {
        VideoController r3 = this.f6695a.f4319m;
        if (r3 == null) goto L8;
        VideoController.VideoLifecycleCallbacks r4 = r3.getVideoLifecycleCallbacks();
        if (r4 == null) goto L9;
        f34.a(this.f6696b, null, new h14(r4, null), 3);
        return;
    L9:
        return;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
    }
}
