package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes.dex */
public final class y43 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f18798a;

    public y43(n03 r3) {
        this.f18798a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        z53 r3 = (z53) this.f18798a.get();
        Intrinsics.h(r3, "randomGenerator");
        r3.getClass();
        return (String) ou2.c(String.valueOf(Random.f86667a.p(Integer.MAX_VALUE)));
    }
}
