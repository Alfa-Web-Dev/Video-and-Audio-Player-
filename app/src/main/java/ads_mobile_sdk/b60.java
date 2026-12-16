package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes.dex */
public final class b60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z53 f947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f948b;

    public b60(z53 r3) {
        Intrinsics.h(r3, "randomGenerator");
        this.f947a = r3;
        this.f948b = -1;
    }

    public final String a() {
        monitor-enter(this);
        this.f947a.getClass();     // Catch: Throwable -> L7
        long r5 = Random.f86667a.t(0, 10000000000000000L);     // Catch: Throwable -> L7
    L5:
        if (r5 != this.f948b) goto L9;
        this.f947a.getClass();     // Catch: Throwable -> L7
        r5 = Random.f86667a.t(0, 10000000000000000L);     // Catch: Throwable -> L7
        goto L5
    L9:
        this.f948b = r5;     // Catch: Throwable -> L7
        String r3 = String.valueOf(r5);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
