package ads_mobile_sdk;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class qm3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f13163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f13164b;

    public qm3(n03 r3, n03 r4) {
        this.f13163a = r3;
        this.f13164b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new pm3((CoroutineContext) this.f13163a.get(), (w42) this.f13164b.get());
    }
}
