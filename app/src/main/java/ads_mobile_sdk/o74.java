package ads_mobile_sdk;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class o74 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f11468b;

    public o74(n03 r3, n03 r4) {
        this.f11467a = r3;
        this.f11468b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new n74((Context) this.f11467a.get(), (ExecutorService) this.f11468b.get());
    }
}
