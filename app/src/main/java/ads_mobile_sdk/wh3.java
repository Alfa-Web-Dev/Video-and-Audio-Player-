package ads_mobile_sdk;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class wh3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f17687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f17688b;

    public wh3(qn0 r3, n03 r4) {
        this.f17687a = r3;
        this.f17688b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new jf3((CoroutineScope) this.f17687a.get(), (zt1) this.f17688b.get());
    }
}
