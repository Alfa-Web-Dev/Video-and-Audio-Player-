package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;

/* JADX INFO: loaded from: classes.dex */
public final class p04 implements VideoController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VideoController.VideoLifecycleCallbacks f12004a;

    public p04() {
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController
    public final VideoController.VideoLifecycleCallbacks getVideoLifecycleCallbacks() {
        monitor-enter(this);
        VideoController.VideoLifecycleCallbacks r3 = this.f12004a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
