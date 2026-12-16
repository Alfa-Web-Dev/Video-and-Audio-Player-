package ads_mobile_sdk;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class gw3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5839a;

    public gw3(ok1 r3) {
        this.f5839a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new wt0((ExecutorService) this.f5839a.get());
    }
}
