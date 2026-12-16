package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;

/* JADX INFO: loaded from: classes.dex */
public final class ff implements AdapterStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdapterStatus.InitializationState f4580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdapterStatus.InitializationState f4583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4585f;

    public ff(AdapterStatus.InitializationState r3, String r4, int r5) {
        this.f4583d = r3;
        this.f4584e = r4;
        this.f4585f = r5;
        this.f4580a = r3;
        this.f4581b = r4;
        this.f4582c = r5;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus
    public final String getDescription() {
        return this.f4581b;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus
    public final AdapterStatus.InitializationState getInitializationState() {
        return this.f4580a;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus
    public final int getLatency() {
        return this.f4582c;
    }

    public final String toString() {
        return "Adapter in state " + this.f4583d + " completed in " + this.f4585f + " with description: " + this.f4584e;
    }
}
