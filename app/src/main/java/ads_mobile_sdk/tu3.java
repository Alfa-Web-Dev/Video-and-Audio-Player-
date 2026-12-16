package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public final class tu3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15657a;

    public tu3(ok1 r3) {
        this.f15657a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new su3((BaseRequest) this.f15657a.get());
    }
}
