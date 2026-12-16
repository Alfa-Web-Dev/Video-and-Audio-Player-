package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s94 implements zq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lo f14302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f14303b;

    public s94(lo r3, AtomicBoolean r4) {
        Intrinsics.h(r3, "appState");
        Intrinsics.h(r4, "isLiveCountDecremented");
        this.f14302a = r3;
        this.f14303b = r4;
    }

    @Override // ads_mobile_sdk.zq2
    public final Object b(Continuation r3) {
        if (this.f14303b.getAndSet(true) == true) goto L6;
        this.f14302a.a();
    L6:
        return Unit.f86163a;
    }
}
