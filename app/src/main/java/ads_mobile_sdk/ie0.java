package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ie0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6998a;

    public ie0(n03 r3) {
        this.f6998a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new he0((CoroutineScope) this.f6998a.get());
    }
}
