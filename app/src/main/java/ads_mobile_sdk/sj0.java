package ads_mobile_sdk;

import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public final class sj0 implements n03 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f14553a;

    public sj0(n03 r3) {
        this.f14553a = (n03) ou2.a(r3);
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return Optional.of(this.f14553a.get());
    }
}
