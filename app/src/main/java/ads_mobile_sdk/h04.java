package ads_mobile_sdk;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h04 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5903a;

    public h04(n03 r3) {
        this.f5903a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        i14 r3 = (i14) this.f5903a.get();
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return (VideoController.VideoLifecycleCallbacks) ou2.c(r3);
    }
}
