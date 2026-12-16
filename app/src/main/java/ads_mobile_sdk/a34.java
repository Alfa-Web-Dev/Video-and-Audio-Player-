package ads_mobile_sdk;

import com.google.common.util.concurrent.FutureCallback;

/* JADX INFO: loaded from: classes.dex */
public final class a34 implements FutureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y14 f118a;

    public a34(y14 r3) {
        this.f118a = r3;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable r3) {
        this.f118a.a(r3);
        this.f118a.a();
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(Object r3) {
        this.f118a.a();
    }
}
