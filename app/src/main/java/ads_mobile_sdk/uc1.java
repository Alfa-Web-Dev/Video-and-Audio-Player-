package ads_mobile_sdk;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class uc1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f15967b;

    public uc1(ok1 r3, n03 r4) {
        this.f15966a = r3;
        this.f15967b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new tc1((ExecutorService) this.f15966a.get(), (b34) this.f15967b.get());
    }
}
