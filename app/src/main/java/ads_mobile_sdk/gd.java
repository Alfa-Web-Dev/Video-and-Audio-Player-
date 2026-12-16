package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public final class gd implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f5480b;

    public gd(n03 r3, ok1 r4) {
        this.f5479a = r3;
        this.f5480b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new fd((cd) this.f5479a.get(), (BaseRequest) this.f5480b.get());
    }
}
