package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public final class js2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8094a;

    public js2(n03 r3) {
        this.f8094a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new is2((BaseRequest) this.f8094a.get());
    }
}
