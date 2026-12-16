package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public final class tr2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15599a;

    public tr2(n03 r3) {
        this.f15599a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new sr2((BaseRequest) this.f15599a.get());
    }
}
