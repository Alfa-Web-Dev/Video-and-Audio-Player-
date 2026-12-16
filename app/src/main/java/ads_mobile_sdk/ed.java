package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public final class ed implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f3627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f3628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f3629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n03 f3630d;

    public ed(n03 r3, n03 r4, n03 r5, n03 r6) {
        this.f3627a = r3;
        this.f3628b = r4;
        this.f3629c = r5;
        this.f3630d = r6;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new dd((String) this.f3627a.get(), (BaseRequest) this.f3628b.get(), (cd) this.f3629c.get(), (zy) this.f3630d.get());
    }
}
