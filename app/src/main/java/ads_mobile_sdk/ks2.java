package ads_mobile_sdk;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ks2 implements ki3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f8879a;

    public ks2() {
        this.f8879a = Executors.newSingleThreadScheduledExecutor();
    }

    @Override // ads_mobile_sdk.ki3
    public final void a() {
    }

    @Override // ads_mobile_sdk.ki3
    public final void a(Runnable r3, long r4) {
        this.f8879a.schedule(r3, r4, TimeUnit.MILLISECONDS);
    }
}
