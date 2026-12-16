package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;

/* JADX INFO: loaded from: classes.dex */
public final class ii3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7070a;

    public ii3(n03 r3) {
        this.f7070a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new hi3((SignalRequest) this.f7070a.get());
    }
}
