package ads_mobile_sdk;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class rs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractExecutorService f13973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m14 f13974b;

    public rs0(ThreadPoolExecutor r3, m14 r4) {
        Intrinsics.h(r3, "executorService");
        Intrinsics.h(r4, "threadFactory");
        this.f13973a = r3;
        this.f13974b = r4;
    }

    public final AbstractExecutorService a() {
        return this.f13973a;
    }
}
