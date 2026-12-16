package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class t8 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15185a;

    public t8(qn0 r3) {
        this.f15185a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        CoroutineScope r3 = (CoroutineScope) this.f15185a.get();
        Intrinsics.h(r3, "scope");
        return (v50) ou2.c(w50.a(r3));
    }
}
